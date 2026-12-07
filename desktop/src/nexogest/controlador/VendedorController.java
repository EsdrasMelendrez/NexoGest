package nexogest.controlador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import nexogest.servicios.ApiClient;
import nexogest.vista.VendedoresView;
import org.json.*;

/** Las filas son una copia de la respuesta HTTP, nunca una base de datos local. */
public class VendedorController {
  private final VendedoresView vista;
  private final DefaultTableModel tabla;
  private JSONArray filas = new JSONArray();
  private boolean ocupado;
  private JSONArray sucursales = new JSONArray();

  private String nombreSucursal(int id) {
    for (int i = 0; i < sucursales.length(); i++)
      if (sucursales.getJSONObject(i).getInt("id_sucursal") == id)
        return sucursales.getJSONObject(i).getString("nombre");
    return "Sin sucursal";
  }

  public VendedorController(VendedoresView vista) {
    this.vista = vista;
    vista.cmbSucursalVendedor.setRenderer(
        new DefaultListCellRenderer() {
          @Override
          public java.awt.Component getListCellRendererComponent(
              JList<?> l, Object valor, int indice, boolean sel, boolean foco) {
            super.getListCellRendererComponent(l, valor, indice, sel, foco);
            if (valor == null)
              setText(
                  vista.cmbSucursalVendedor.getItemCount() == 0
                      ? "Crea una sucursal y pulsa Cargar"
                      : "Selecciona una sucursal");
            return this;
          }
        });
    tabla =
        new DefaultTableModel(
            new String[] {"ID", "Nombre", "Apellido", "Teléfono", "Correo", "Sucursal"}, 0) {
          @Override
          public boolean isCellEditable(int f, int c) {
            return false;
          }
        };
    vista.tblVendedores.setModel(tabla);
    new nexogest.vista.util.FiltroTabla(
        vista.tblVendedores,
        vista.txtBuscar,
        vista.btnBuscar,
        vista.btnLimpiarBusqueda,
        vista.lblResultados);
    vista.tblVendedores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    vista.tblVendedores.setColumnSelectionAllowed(false);
    vista.tblVendedores.setRowSelectionAllowed(true);
    vista.txtCodigoVendedor.setEditable(false);
    vista.cmbSucursalVendedor.removeAllItems();
    // Las sucursales se consultan al final del constructor.
    vista.btnNuevoVendedor.addActionListener(e -> limpiar());
    vista.btnCargarVendedores.addActionListener(e -> ejecutar(null, null, true));
    vista.btnAgregarVendedor.addActionListener(e -> guardar(false));
    vista.btnEditarVendedor.addActionListener(e -> guardar(true));
    vista.btnEliminarVendedor.addActionListener(e -> eliminar());
    vista
        .tblVendedores
        .getSelectionModel()
        .addListSelectionListener(
            e -> {
              if (!e.getValueIsAdjusting()) {
                llenar();
                estado();
              }
            });
    limpiar();
    ejecutar(null, null, false);
  }

  private JSONObject respuesta(String json) {
    JSONObject r = new JSONObject(json);
    if (!r.optBoolean("ok"))
      throw new IllegalArgumentException(r.optString("mensaje", "Error de API"));
    return r;
  }

  private JSONObject seleccionado() {
    int f = vista.tblVendedores.getSelectedRow();
    if (f < 0) return null;
    f = vista.tblVendedores.convertRowIndexToModel(f);
    return f < filas.length() ? filas.getJSONObject(f) : null;
  }

  private void estado() {
    boolean seleccionado = seleccionado() != null;
    vista.btnBuscar.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.btnLimpiarBusqueda.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.txtBuscar.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.btnNuevoVendedor.setEnabled(!ocupado);
    vista.btnCargarVendedores.setEnabled(!ocupado);
    vista.btnAgregarVendedor.setEnabled(!ocupado && !seleccionado);
    vista.btnEditarVendedor.setEnabled(!ocupado && seleccionado);
    vista.btnEliminarVendedor.setEnabled(!ocupado && seleccionado);
    vista.tblVendedores.setEnabled(!ocupado);
    vista.txtNombreVendedor.setEditable(!ocupado);
    vista.txtApellidoVendedor.setEditable(!ocupado);
    vista.txtTelefonoVendedor.setEditable(!ocupado);
    vista.txtCorreoVendedor.setEditable(!ocupado);
    vista.cmbSucursalVendedor.setEnabled(!ocupado);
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
        salida.put(
            "sucursales",
            respuesta(ApiClient.get(ApiClient.url("sucursales"))).getJSONArray("data"));
        if (cargar)
          salida.put(
              "data", respuesta(ApiClient.get(ApiClient.url("vendedores"))).getJSONArray("data"));
        return salida;
      }

      @Override
      protected void done() {
        try {
          JSONObject salida = get();
          sucursales = salida.getJSONArray("sucursales");
          vista.cmbSucursalVendedor.removeAllItems();
          for (int i = 0; i < sucursales.length(); i++) {
            JSONObject s = sucursales.getJSONObject(i);
            vista.cmbSucursalVendedor.addItem(
                s.getInt("id_sucursal") + " - " + s.getString("nombre"));
          }
          if (cargar) {
            vista.tblVendedores.clearSelection();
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
                    c.getInt("id_usuario"),
                    c.optString("nombre", ""),
                    c.optString("apellido", ""),
                    c.optString("telefono", ""),
                    c.optString("email", ""),
                    nombreSucursal(c.optInt("id_sucursal", -1))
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
    datos.put("nombre", vista.txtNombreVendedor.getText().trim());
    datos.put("apellido", vista.txtApellidoVendedor.getText().trim());
    datos.put("telefono", vista.txtTelefonoVendedor.getText().trim());
    datos.put("email", vista.txtCorreoVendedor.getText().trim());
    int indice = vista.cmbSucursalVendedor.getSelectedIndex();
    if (indice < 0)
      throw new IllegalArgumentException(
          "Seleccione una sucursal. Cree una en Sucursales si no existe.");
    datos.put("id_sucursal", sucursales.getJSONObject(indice).getInt("id_sucursal"));
    if (datos.optString("nombre").isBlank())
      throw new IllegalArgumentException("El nombre es obligatorio.");
    if (original == null) {
      String usuario =
          JOptionPane.showInputDialog(vista, "Usuario para iniciar sesión (opcional):", "");
      if (usuario == null) return null;
      if (!usuario.isBlank()) {
        JPasswordField clave = new JPasswordField();
        if (JOptionPane.showConfirmDialog(
                vista, clave, "Contraseña (mínimo 8 caracteres)", JOptionPane.OK_CANCEL_OPTION)
            != JOptionPane.OK_OPTION) return null;
        String valor = new String(clave.getPassword());
        if (valor.length() < 8)
          throw new IllegalArgumentException("La clave debe tener al menos 8 caracteres.");
        datos.put("usuario", usuario.trim());
        datos.put("clave", valor);
      }
    }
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
          ApiClient.url("vendedores") + (editar ? "/" + original.getInt("id_usuario") : "");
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
                ApiClient.delete(ApiClient.url("vendedores/") + original.getInt("id_usuario"))),
        "Registro eliminado.",
        true);
  }

  private void llenar() {
    JSONObject c = seleccionado();
    if (c == null) return;
    vista.txtCodigoVendedor.setText(String.valueOf(c.getInt("id_usuario")));
    vista.txtNombreVendedor.setText(c.optString("nombre", ""));
    vista.txtApellidoVendedor.setText(c.optString("apellido", ""));
    vista.txtTelefonoVendedor.setText(c.optString("telefono", ""));
    vista.txtCorreoVendedor.setText(c.optString("email", ""));
    vista.cmbSucursalVendedor.setSelectedIndex(-1);
    for (int i = 0; i < sucursales.length(); i++)
      if (sucursales.getJSONObject(i).getInt("id_sucursal") == c.optInt("id_sucursal", -1))
        vista.cmbSucursalVendedor.setSelectedIndex(i);
  }

  private void limpiar() {
    vista.tblVendedores.clearSelection();
    vista.txtCodigoVendedor.setText("Automático");
    vista.txtNombreVendedor.setText("");
    vista.txtApellidoVendedor.setText("");
    vista.txtTelefonoVendedor.setText("");
    vista.txtCorreoVendedor.setText("");
    vista.cmbSucursalVendedor.setSelectedIndex(-1);
    estado();
  }
}
