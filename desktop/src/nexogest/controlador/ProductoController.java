package nexogest.controlador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import nexogest.servicios.ApiClient;
import nexogest.vista.ProductosView;
import org.json.*;

/** Las filas son una copia de la respuesta HTTP, nunca una base de datos local. */
public class ProductoController {
  private final ProductosView vista;
  private final DefaultTableModel tabla;
  private JSONArray filas = new JSONArray();
  private boolean ocupado;

  public ProductoController(ProductosView vista) {
    this.vista = vista;
    tabla =
        new DefaultTableModel(new String[] {"ID", "Nombre", "Precio", "Stock"}, 0) {
          @Override
          public boolean isCellEditable(int f, int c) {
            return false;
          }
        };
    vista.tblProductos.setModel(tabla);
    new nexogest.vista.util.FiltroTabla(
        vista.tblProductos,
        vista.txtBuscar,
        vista.btnBuscar,
        vista.btnLimpiarBusqueda,
        vista.lblResultados);
    vista.tblProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    vista.tblProductos.setColumnSelectionAllowed(false);
    vista.tblProductos.setRowSelectionAllowed(true);
    vista.txtIdProducto.setEditable(false);

    vista.btnNuevoProducto.addActionListener(e -> limpiar());
    vista.btnCargarProductos.addActionListener(e -> ejecutar(null, null, true));
    vista.btnAgregarProducto.addActionListener(e -> guardar(false));
    vista.btnEditarProducto.addActionListener(e -> guardar(true));
    vista.btnEliminarProducto.addActionListener(e -> eliminar());
    vista
        .tblProductos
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
    int f = vista.tblProductos.getSelectedRow();
    if (f < 0) return null;
    f = vista.tblProductos.convertRowIndexToModel(f);
    return f < filas.length() ? filas.getJSONObject(f) : null;
  }

  private void estado() {
    boolean seleccionado = seleccionado() != null;
    vista.btnBuscar.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.btnLimpiarBusqueda.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.txtBuscar.setEnabled(!ocupado && tabla.getRowCount() > 0);
    vista.btnNuevoProducto.setEnabled(!ocupado);
    vista.btnCargarProductos.setEnabled(!ocupado);
    vista.btnAgregarProducto.setEnabled(!ocupado && !seleccionado);
    vista.btnEditarProducto.setEnabled(!ocupado && seleccionado);
    vista.btnEliminarProducto.setEnabled(!ocupado && seleccionado);
    vista.tblProductos.setEnabled(!ocupado);
    vista.txtNombreProducto.setEditable(!ocupado);
    vista.txtPrecioProducto.setEditable(!ocupado);
    vista.txtStockProducto.setEditable(!ocupado);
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
              "data", respuesta(ApiClient.get(ApiClient.url("productos"))).getJSONArray("data"));
        return salida;
      }

      @Override
      protected void done() {
        try {
          JSONObject salida = get();

          if (cargar) {
            vista.tblProductos.clearSelection();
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
                    c.getInt("id_producto"),
                    c.optString("nombre", ""),
                    c.optString("precio_venta", ""),
                    c.optString("stock", "")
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
    datos.put("nombre", vista.txtNombreProducto.getText().trim());
    datos.put("precio_venta", vista.txtPrecioProducto.getText().trim());
    datos.put("stock", vista.txtStockProducto.getText().trim());
    if (datos.optString("nombre").isBlank())
      throw new IllegalArgumentException("El nombre es obligatorio.");
    try {
      java.math.BigDecimal precio = new java.math.BigDecimal(datos.getString("precio_venta"));
      if (precio.signum() < 0 || precio.scale() > 2) throw new NumberFormatException();
      datos.put("precio_venta", precio.setScale(2).toPlainString());
      int stock = Integer.parseInt(datos.getString("stock"));
      if (stock < 0) throw new NumberFormatException();
      datos.put("stock", stock);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(
          "Precio: importe no negativo con máximo 2 decimales. Stock: entero no negativo.");
    }
    String costo =
        JOptionPane.showInputDialog(
            vista, "Costo de compra (Q):", datos.optString("costo", "0.00"));
    if (costo == null) return null;
    try {
      java.math.BigDecimal importe = new java.math.BigDecimal(costo.trim());
      if (importe.signum() < 0 || importe.scale() > 2) throw new NumberFormatException();
      datos.put("costo", importe.setScale(2).toPlainString());
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Costo inválido.");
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
          ApiClient.url("productos") + (editar ? "/" + original.getInt("id_producto") : "");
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
                ApiClient.delete(ApiClient.url("productos/") + original.getInt("id_producto"))),
        "Registro eliminado.",
        true);
  }

  private void llenar() {
    JSONObject c = seleccionado();
    if (c == null) return;
    vista.txtIdProducto.setText(String.valueOf(c.getInt("id_producto")));
    vista.txtNombreProducto.setText(c.optString("nombre", ""));
    vista.txtPrecioProducto.setText(c.optString("precio_venta", ""));
    vista.txtStockProducto.setText(c.optString("stock", ""));
  }

  private void limpiar() {
    vista.tblProductos.clearSelection();
    vista.txtIdProducto.setText("Automático");
    vista.txtNombreProducto.setText("");
    vista.txtPrecioProducto.setText("");
    vista.txtStockProducto.setText("");
    estado();
  }
}
