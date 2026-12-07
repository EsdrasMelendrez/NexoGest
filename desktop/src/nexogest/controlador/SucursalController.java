package nexogest.controlador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import nexogest.servicios.ApiClient;
import nexogest.vista.SucursalesView;
import org.json.*;

/** Las filas son una copia de la respuesta HTTP, nunca una base de datos local. */
public class SucursalController {
  private final SucursalesView vista;
  private final DefaultTableModel tabla;
  private JSONArray filas = new JSONArray();
  private boolean ocupado;

  public SucursalController(SucursalesView vista) {
    this.vista = vista;
    tabla =
        new DefaultTableModel(
            new String[] {"ID", "Nombre", "Departamento", "Municipio", "Dirección", "Teléfono"},
            0) {
          @Override
          public boolean isCellEditable(int f, int c) {
            return false;
          }
        };
    vista.tblSucursales.setModel(tabla);
    new nexogest.vista.util.FiltroTabla(
        vista.tblSucursales,
        vista.txtBuscar,
        vista.btnBuscar,
        vista.btnLimpiarBusqueda,
        vista.lblResultados);
    vista.tblSucursales.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    vista.tblSucursales.setColumnSelectionAllowed(false);
    vista.tblSucursales.setRowSelectionAllowed(true);
    vista.txtCodigoSucursal.setEditable(false);

    vista.cmbDepartamentoSucursal.setModel(
        new DefaultComboBoxModel<>(nexogest.datos.GeografiaGuatemala.departamentos()));
    vista.cmbDepartamentoSucursal.addActionListener(e -> actualizarMunicipios());
    vista.cmbMunicipioSucursal.removeAllItems();
    vista.cmbDepartamentoSucursal.setEditable(false);
    vista.cmbMunicipioSucursal.setEditable(false);
    vista.cmbMunicipioSucursal.setToolTipText(
        "Selecciona primero un departamento y luego su municipio.");
    vista.btnNuevoSucursal.addActionListener(e -> limpiar());
    vista.btnCargarSucursales.addActionListener(e -> ejecutar(null, null, true));
    vista.btnAgregarSucursal.addActionListener(e -> guardar(false));
    vista.btnEditarSucursal.addActionListener(e -> guardar(true));
    vista.btnEliminarSucursal.addActionListener(e -> eliminar());
    vista
        .tblSucursales
        .getSelectionModel()
        .addListSelectionListener(
            e -> {
              if (!e.getValueIsAdjusting()) {
                llenar();
                estado();
              }
            });
    limpiar();
    // La tabla se carga únicamente al pulsar Cargar.
  }

  private void actualizarMunicipios() {
    Object valor = vista.cmbDepartamentoSucursal.getSelectedItem();
    vista.cmbMunicipioSucursal.removeAllItems();
    for (String municipio : nexogest.datos.GeografiaGuatemala.municipios(String.valueOf(valor)))
      vista.cmbMunicipioSucursal.addItem(municipio);
    vista.cmbMunicipioSucursal.setSelectedIndex(-1);
  }

  private JSONObject respuesta(String json) {
    JSONObject r = new JSONObject(json);
    if (!r.optBoolean("ok"))
      throw new IllegalArgumentException(r.optString("mensaje", "Error de API"));
    return r;
  }

  private JSONObject seleccionado() {
    int f = vista.tblSucursales.getSelectedRow();
    if (f < 0) return null;
    f = vista.tblSucursales.convertRowIndexToModel(f);
    return f < filas.length() ? filas.getJSONObject(f) : null;
  }

  private void estado() {
    boolean seleccionado = seleccionado() != null;
    vista.btnBuscar.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.btnLimpiarBusqueda.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.txtBuscar.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.btnNuevoSucursal.setEnabled(!ocupado);
    vista.btnCargarSucursales.setEnabled(!ocupado);
    vista.btnAgregarSucursal.setEnabled(!ocupado && !seleccionado);
    vista.btnEditarSucursal.setEnabled(!ocupado && seleccionado);
    vista.btnEliminarSucursal.setEnabled(!ocupado && seleccionado);
    vista.tblSucursales.setEnabled(!ocupado);
    vista.txtNombreSucursal.setEditable(!ocupado);
    vista.cmbDepartamentoSucursal.setEnabled(!ocupado);
    vista.cmbMunicipioSucursal.setEnabled(!ocupado);
    vista.txtDireccionSucursal.setEditable(!ocupado);
    vista.txtTelefonoSucursal.setEditable(!ocupado);
  }

  @FunctionalInterface
  private interface Operacion {
    void ejecutar() throws Exception;
  }

  private void ejecutar(Operacion operacion, String mensaje, boolean cargar) {
    if (ocupado) return;
    ocupado = true;
    estado();
    vista.lblResultados.setText("Consultando…");
    new SwingWorker<JSONObject, Void>() {
      boolean confirmado;

      @Override
      protected JSONObject doInBackground() throws Exception {
        if (operacion != null) {
          operacion.ejecutar();
          confirmado = true;
        }
        JSONObject salida = new JSONObject();

        if (cargar)
          salida.put(
              "data", respuesta(ApiClient.get(ApiClient.url("sucursales"))).getJSONArray("data"));
        return salida;
      }

      @Override
      protected void done() {
        try {
          JSONObject salida = get();

          if (cargar) {
            vista.tblSucursales.clearSelection();
            tabla.setRowCount(0);
            filas = salida.getJSONArray("data");
            vista.lblResultados.setText(
                filas.isEmpty()
                    ? "Sin coincidencias para esta búsqueda"
                    : filas.length() + " registros encontrados");
            for (int i = 0; i < filas.length(); i++) {
              JSONObject c = filas.getJSONObject(i);
              tabla.addRow(
                  new Object[] {
                    c.getInt("id_sucursal"),
                    c.optString("nombre", ""),
                    c.optString("departamento", ""),
                    c.optString("municipio", ""),
                    c.optString("direccion", ""),
                    c.optString("telefono", "")
                  });
            }
            limpiar();
          }
          if (mensaje != null) JOptionPane.showMessageDialog(vista, mensaje);
        } catch (Exception e) {
          Throwable causa = e.getCause() == null ? e : e.getCause();
          vista.lblResultados.setText("No se pudo actualizar la consulta");
          if (confirmado) {
            filas = new JSONArray();
            tabla.setRowCount(0);
            limpiar();
          }
          JOptionPane.showMessageDialog(
              vista,
              (confirmado
                      ? "El cambio se guardó, pero falló la recarga. Pulse Cargar; no repita el"
                          + " guardado.\n"
                      : "")
                  + causa.getMessage(),
              "API",
              JOptionPane.ERROR_MESSAGE);
        } finally {
          ocupado = false;
          estado();
        }
      }
    }.execute();
  }

  private JSONObject capturar(JSONObject original) {
    JSONObject datos = original == null ? new JSONObject() : new JSONObject(original.toString());
    datos.put("nombre", vista.txtNombreSucursal.getText().trim());
    datos.put(
        "departamento",
        java.util.Objects.toString(vista.cmbDepartamentoSucursal.getSelectedItem(), "").trim());
    datos.put(
        "municipio",
        java.util.Objects.toString(vista.cmbMunicipioSucursal.getSelectedItem(), "").trim());
    datos.put("direccion", vista.txtDireccionSucursal.getText().trim());
    datos.put("telefono", vista.txtTelefonoSucursal.getText().trim());
    if (datos.optString("departamento").isBlank() || datos.optString("municipio").isBlank())
      throw new IllegalArgumentException("Seleccione departamento y municipio.");
    if (datos.optString("nombre").isBlank())
      throw new IllegalArgumentException("El nombre es obligatorio.");

    return datos;
  }

  private void guardar(boolean editar) {
    JSONObject original = seleccionado();
    if (editar && original == null) return;
    try {
      JSONObject datos = capturar(editar ? original : null);
      if (datos == null) return;
      if (editar && datos.similar(original)) {
        JOptionPane.showMessageDialog(vista, "Modifique los campos antes de editar.");
        return;
      }
      String url =
          ApiClient.url("sucursales") + (editar ? "/" + original.getInt("id_sucursal") : "");
      ejecutar(
          () ->
              respuesta(
                  editar
                      ? ApiClient.put(url, datos.toString())
                      : ApiClient.post(url, datos.toString())),
          editar ? "Cambio realizado con éxito." : "Registro guardado en MySQL.",
          true);
    } catch (Exception e) {
      JOptionPane.showMessageDialog(vista, e.getMessage());
    }
  }

  private void eliminar() {
    JSONObject original = seleccionado();
    if (original == null) return;
    if (JOptionPane.showConfirmDialog(
            vista, "¿Eliminar este registro de MySQL?", "Confirmar", JOptionPane.YES_NO_OPTION)
        != JOptionPane.YES_OPTION) return;
    ejecutar(
        () ->
            respuesta(
                ApiClient.delete(ApiClient.url("sucursales/") + original.getInt("id_sucursal"))),
        "Registro eliminado.",
        true);
  }

  // Conserva ubicaciones históricas aunque su escritura difiera del catálogo local.
  private void seleccionarUbicacion(JComboBox<String> combo, String valor) {
    if (valor.isBlank()) {
      combo.setSelectedIndex(-1);
      return;
    }
    boolean existe = false;
    for (int i = 0; i < combo.getItemCount(); i++)
      if (valor.equals(combo.getItemAt(i))) existe = true;
    if (!existe) combo.addItem(valor);
    combo.setSelectedItem(valor);
  }

  private void llenar() {
    JSONObject c = seleccionado();
    if (c == null) return;
    vista.txtCodigoSucursal.setText(String.valueOf(c.getInt("id_sucursal")));
    vista.txtNombreSucursal.setText(c.optString("nombre", ""));
    seleccionarUbicacion(vista.cmbDepartamentoSucursal, c.optString("departamento", ""));
    seleccionarUbicacion(vista.cmbMunicipioSucursal, c.optString("municipio", ""));
    vista.txtDireccionSucursal.setText(c.optString("direccion", ""));
    vista.txtTelefonoSucursal.setText(c.optString("telefono", ""));
  }

  private void limpiar() {
    vista.tblSucursales.clearSelection();
    vista.txtCodigoSucursal.setText("Automático");
    vista.txtNombreSucursal.setText("");
    vista.cmbDepartamentoSucursal.setSelectedIndex(-1);
    vista.cmbMunicipioSucursal.setSelectedIndex(-1);
    vista.txtDireccionSucursal.setText("");
    vista.txtTelefonoSucursal.setText("");
    estado();
  }
}
