package nexogest.controlador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import nexogest.servicios.ApiClient;
import nexogest.vista.ClientesView;
import org.json.*;

/** Las filas son una copia de la respuesta HTTP, nunca una base de datos local. */
public class ClienteController {
  private final ClientesView vista;
  private final DefaultTableModel tabla;
  private JSONArray filas = new JSONArray();
  private boolean ocupado;

  public ClienteController(ClientesView vista) {
    this.vista = vista;
    tabla =
        new DefaultTableModel(new String[] {"ID", "Nombre", "NIT", "Teléfono", "Correo"}, 0) {
          @Override
          public boolean isCellEditable(int f, int c) {
            return false;
          }
        };
    vista.tblClientes.setModel(tabla);
    new nexogest.vista.util.FiltroTabla(
        vista.tblClientes,
        vista.txtBuscar,
        vista.btnBuscar,
        vista.btnLimpiarBusqueda,
        vista.lblResultados);
    vista.tblClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    vista.tblClientes.setColumnSelectionAllowed(false);
    vista.tblClientes.setRowSelectionAllowed(true);
    vista.txtCodigoCliente.setEditable(false);

    vista.btnNuevoCliente.addActionListener(e -> limpiar());
    vista.btnCargarClientes.addActionListener(e -> ejecutar(null, null, true));
    vista.btnAgregarCliente.addActionListener(e -> guardar(false));
    vista.btnEditarCliente.addActionListener(e -> guardar(true));
    vista.btnEliminarCliente.addActionListener(e -> eliminar());
    vista
        .tblClientes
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

  private JSONObject respuesta(String json) {
    JSONObject r = new JSONObject(json);
    if (!r.optBoolean("ok"))
      throw new IllegalArgumentException(r.optString("mensaje", "Error de API"));
    return r;
  }

  private JSONObject seleccionado() {
    int f = vista.tblClientes.getSelectedRow();
    if (f < 0) return null;
    f = vista.tblClientes.convertRowIndexToModel(f);
    return f < filas.length() ? filas.getJSONObject(f) : null;
  }

  private void estado() {
    boolean seleccionado = seleccionado() != null;
    vista.btnBuscar.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.btnLimpiarBusqueda.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.txtBuscar.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.btnNuevoCliente.setEnabled(!ocupado);
    vista.btnCargarClientes.setEnabled(!ocupado);
    vista.btnAgregarCliente.setEnabled(!ocupado && !seleccionado);
    vista.btnEditarCliente.setEnabled(!ocupado && seleccionado);
    vista.btnEliminarCliente.setEnabled(!ocupado && seleccionado);
    vista.tblClientes.setEnabled(!ocupado);
    vista.txtNombreCliente.setEditable(!ocupado);
    vista.txtNitCliente.setEditable(!ocupado);
    vista.txtTelefonoCliente.setEditable(!ocupado);
    vista.txtCorreoCliente.setEditable(!ocupado);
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
              "data", respuesta(ApiClient.get(ApiClient.url("clientes"))).getJSONArray("data"));
        return salida;
      }

      @Override
      protected void done() {
        try {
          JSONObject salida = get();

          if (cargar) {
            vista.tblClientes.clearSelection();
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
                    c.getInt("id_cliente"),
                    c.optString("nombre", ""),
                    c.optString("nit", ""),
                    c.optString("telefono", ""),
                    c.optString("email", "")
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
    datos.put("nombre", vista.txtNombreCliente.getText().trim());
    datos.put("nit", vista.txtNitCliente.getText().trim());
    datos.put("telefono", vista.txtTelefonoCliente.getText().trim());
    datos.put("email", vista.txtCorreoCliente.getText().trim());
    if (datos.optString("nombre").isBlank())
      throw new IllegalArgumentException("El nombre es obligatorio.");
    if (datos.optString("nit").isBlank()) datos.put("nit", "CF");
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
      String url = ApiClient.url("clientes") + (editar ? "/" + original.getInt("id_cliente") : "");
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
            respuesta(ApiClient.delete(ApiClient.url("clientes/") + original.getInt("id_cliente"))),
        "Registro eliminado.",
        true);
  }

  private void llenar() {
    JSONObject c = seleccionado();
    if (c == null) return;
    vista.txtCodigoCliente.setText(String.valueOf(c.getInt("id_cliente")));
    vista.txtNombreCliente.setText(c.optString("nombre", ""));
    vista.txtNitCliente.setText(c.optString("nit", ""));
    vista.txtTelefonoCliente.setText(c.optString("telefono", ""));
    vista.txtCorreoCliente.setText(c.optString("email", ""));
  }

  private void limpiar() {
    vista.tblClientes.clearSelection();
    vista.txtCodigoCliente.setText("Automático");
    vista.txtNombreCliente.setText("");
    vista.txtNitCliente.setText("");
    vista.txtTelefonoCliente.setText("");
    vista.txtCorreoCliente.setText("");
    estado();
  }
}
