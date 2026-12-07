package nexogest.controlador;

import java.math.BigDecimal;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import nexogest.servicios.ApiClient;
import nexogest.vista.VentasView;
import org.json.*;

/** Solo el borrador vive en memoria. Las ventas y el stock se guardan en MySQL. */
public class VentaController {
  private final VentasView vista;
  private final DefaultTableModel tablaDetalle, tablaVentas;
  private JSONArray clientes = new JSONArray(),
      vendedores = new JSONArray(),
      sucursales = new JSONArray(),
      productos = new JSONArray();
  private JSONArray detalles = new JSONArray();
  private JSONObject ventaActual;
  private boolean ocupado, cargando;
  private int idSucursal = -1;

  public VentaController(VentasView vista) {
    this.vista = vista;
    tablaDetalle = modelo(new String[] {"Producto", "Cantidad", "Precio unitario", "Subtotal"});
    tablaVentas =
        modelo(
            new String[] {
              "ID", "Fecha", "Cliente", "Vendedor", "Sucursal", "Pago", "Estado", "Total"
            });
    vista.tblDetalle.setModel(tablaDetalle);
    vista.tblVentas.setModel(tablaVentas);
    new nexogest.vista.util.FiltroTabla(
        vista.tblVentas,
        vista.txtBuscarVentas,
        vista.btnBuscarVentas,
        vista.btnLimpiarBusquedaVentas,
        vista.lblResultadosVentas);
    vista.tblDetalle.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    vista.tblVentas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    vista.cmbEstado.setModel(new DefaultComboBoxModel<>(new String[] {"COMPLETADA", "ANULADA"}));
    vista.btnAgregarDetalle.addActionListener(e -> agregarDetalle());
    vista.btnQuitarDetalle.addActionListener(
        e -> {
          int fila = vista.tblDetalle.getSelectedRow();
          if (fila >= 0) {
            detalles.remove(vista.tblDetalle.convertRowIndexToModel(fila));
            mostrarDetalle();
          }
        });
    vista.btnNuevaVenta.addActionListener(
        e -> {
          limpiar();
          cargarCatalogos();
        });
    vista.btnActualizarListas.addActionListener(e -> cargarCatalogos());
    indicarVacio(vista.cmbCliente, "Sin clientes: agrega uno en Clientes");
    indicarVacio(vista.cmbVendedor, "Sin vendedores: agrega uno en Vendedores");
    indicarVacio(vista.cmbProducto, "Sin productos: agrega uno en Productos");
    vista.btnRegistrarVenta.addActionListener(e -> guardar(false));
    vista.btnActualizarVenta.addActionListener(e -> guardar(true));
    vista.btnEliminarVenta.addActionListener(e -> eliminar());
    vista.btnCargarVentas.addActionListener(e -> cargarHistorial(true));
    vista.cmbVendedor.addActionListener(
        e -> {
          if (!cargando) sincronizarSucursal();
        });
    vista
        .tblVentas
        .getSelectionModel()
        .addListSelectionListener(
            e -> {
              if (!e.getValueIsAdjusting() && !ocupado) seleccionarVenta();
            });
    limpiar();
    cargarCatalogos();
  }

  private DefaultTableModel modelo(String[] columnas) {
    return new DefaultTableModel(columnas, 0) {
      @Override
      public boolean isCellEditable(int f, int c) {
        return false;
      }
    };
  }

  private JSONObject respuesta(String texto) {
    JSONObject r = new JSONObject(texto);
    if (!r.optBoolean("ok"))
      throw new IllegalArgumentException(r.optString("mensaje", "Error API"));
    return r;
  }

  private JSONArray lista(String ruta) throws Exception {
    return respuesta(ApiClient.get(ApiClient.url(ruta))).getJSONArray("data");
  }

  @FunctionalInterface
  private interface Tarea {
    JSONObject ejecutar() throws Exception;
  }

  private void ejecutar(Tarea tarea, java.util.function.Consumer<JSONObject> alTerminar) {
    if (ocupado) return;
    ocupado = true;
    estado();
    new SwingWorker<JSONObject, Void>() {
      @Override
      protected JSONObject doInBackground() throws Exception {
        return tarea.ejecutar();
      }

      @Override
      protected void done() {
        JSONObject resultado;
        try {
          resultado = get();
        } catch (Exception e) {
          Throwable c = e.getCause() == null ? e : e.getCause();
          ocupado = false;
          estado();
          mensaje(c.getMessage());
          return;
        }
        ocupado = false;
        estado();
        alTerminar.accept(resultado);
      }
    }.execute();
  }

  private void estado() {
    boolean libre = !ocupado;
    vista.btnBuscarVentas.setEnabled(libre && tablaVentas.getRowCount() > 0);
    vista.btnLimpiarBusquedaVentas.setEnabled(libre && tablaVentas.getRowCount() > 0);
    vista.txtBuscarVentas.setEnabled(libre && tablaVentas.getRowCount() > 0);
    vista.btnActualizarListas.setEnabled(libre);
    vista.btnNuevaVenta.setEnabled(libre);
    vista.btnCargarVentas.setEnabled(libre);
    vista.btnRegistrarVenta.setEnabled(libre && ventaActual == null);
    vista.btnActualizarVenta.setEnabled(libre && ventaActual != null);
    vista.btnEliminarVenta.setEnabled(libre && ventaActual != null);
    vista.btnAgregarDetalle.setEnabled(libre && !productos.isEmpty());
    vista.btnQuitarDetalle.setEnabled(libre);
    vista.cmbCliente.setEnabled(libre);
    vista.cmbVendedor.setEnabled(libre);
    vista.txtSucursal.setEditable(false); // Se deriva del vendedor por ID.
    vista.cmbProducto.setEnabled(libre);
    vista.cmbMetodoPago.setEnabled(libre);
    vista.cmbEstado.setEnabled(libre);
    vista.spnCantidad.setEnabled(libre);
    vista.tblVentas.setEnabled(libre);
    vista.tblDetalle.setEnabled(libre);
  }

  private void indicarVacio(JComboBox<String> combo, String texto) {
    combo.setRenderer(
        new DefaultListCellRenderer() {
          @Override
          public java.awt.Component getListCellRendererComponent(
              JList<?> l, Object valor, int indice, boolean seleccionado, boolean foco) {
            super.getListCellRendererComponent(l, valor, indice, seleccionado, foco);
            if (valor == null) {
              setText(combo.getItemCount() == 0 ? texto : "Selecciona una opción");
              setForeground(new java.awt.Color(100, 116, 139));
            }
            return this;
          }
        });
  }

  private JSONObject catalogos() throws Exception {
    JSONObject salida = new JSONObject();
    JSONArray errores = new JSONArray();
    for (String ruta : new String[] {"clientes", "vendedores", "sucursales", "productos"}) {
      try {
        salida.put(ruta, lista(ruta));
      } catch (Exception e) {
        salida.put(ruta, new JSONArray());
        errores.put(ruta + ": " + e.getMessage());
      }
    }
    return salida.put("errores", errores);
  }

  private void cargarCatalogos() {
    ejecutar(this::catalogos, this::aplicarCatalogos);
  }

  private void combo(JComboBox<String> combo, JSONArray filas, String id) {
    combo.removeAllItems();
    for (int i = 0; i < filas.length(); i++) {
      JSONObject o = filas.getJSONObject(i);
      String etiqueta = o.getInt(id) + " - " + o.getString("nombre");
      if (id.equals("id_usuario")) etiqueta += " " + o.optString("apellido", "");
      if (id.equals("id_producto"))
        etiqueta += " (Q" + o.optString("precio_venta") + ", stock " + o.optInt("stock") + ")";
      combo.addItem(etiqueta);
    }
  }

  private void aplicarCatalogos(JSONObject datos) {
    int cliente = idElegido(vista.cmbCliente, clientes, "id_cliente"),
        vendedor = idElegido(vista.cmbVendedor, vendedores, "id_usuario"),
        producto = idElegido(vista.cmbProducto, productos, "id_producto");
    cargando = true;
    clientes = datos.getJSONArray("clientes");
    vendedores = datos.getJSONArray("vendedores");
    sucursales = datos.getJSONArray("sucursales");
    productos = datos.getJSONArray("productos");
    combo(vista.cmbCliente, clientes, "id_cliente");
    combo(vista.cmbVendedor, vendedores, "id_usuario");
    combo(vista.cmbProducto, productos, "id_producto");
    if (cliente > 0) elegir(vista.cmbCliente, clientes, "id_cliente", cliente);
    if (vendedor > 0) elegir(vista.cmbVendedor, vendedores, "id_usuario", vendedor);
    if (producto > 0) elegir(vista.cmbProducto, productos, "id_producto", producto);
    cargando = false;
    sincronizarSucursal();
    JSONArray errores = datos.optJSONArray("errores");
    String resumen =
        clientes.length()
            + " clientes · "
            + vendedores.length()
            + " vendedores · "
            + productos.length()
            + " productos";
    vista.lblEstadoListas.setText(
        errores != null && !errores.isEmpty()
            ? "Hay consultas pendientes. Pulsa Actualizar listas."
            : resumen);
    vista.lblEstadoListas.setToolTipText(resumen);
    estado();
    if (errores != null && !errores.isEmpty())
      mensaje(
          "No se pudieron cargar algunas listas:\n"
              + String.join(
                  "\n", errores.toList().stream().map(Object::toString).toArray(String[]::new))
              + "\nComprueba la API y la migración SQL. Las demás listas sí están disponibles.");
  }

  private int idElegido(JComboBox<String> combo, JSONArray filas, String campo) {
    int i = combo.getSelectedIndex();
    return i >= 0 && i < filas.length() ? filas.getJSONObject(i).optInt(campo, -1) : -1;
  }

  private void elegir(JComboBox<String> combo, JSONArray filas, String campo, int id) {
    combo.setSelectedIndex(-1);
    for (int i = 0; i < filas.length(); i++)
      if (filas.getJSONObject(i).getInt(campo) == id) {
        combo.setSelectedIndex(i);
        return;
      }
  }

  private void sincronizarSucursal() {
    int i = vista.cmbVendedor.getSelectedIndex();
    mostrarSucursal(i < 0 ? -1 : vendedores.getJSONObject(i).optInt("id_sucursal", -1));
  }

  private void mostrarSucursal(int id) {
    idSucursal = -1;
    vista.txtSucursal.setText("Sin sucursal asignada al vendedor");
    for (Object o : sucursales) {
      JSONObject r = (JSONObject) o;
      if (r.getInt("id_sucursal") == id) {
        idSucursal = id;
        vista.txtSucursal.setText(id + " · " + r.getString("nombre"));
        return;
      }
    }
  }

  private void agregarDetalle() {
    int indice = vista.cmbProducto.getSelectedIndex();
    if (indice < 0) {
      mensaje("Cree y cargue productos antes de registrar una venta.");
      return;
    }
    try {
      vista.spnCantidad.commitEdit();
      int cantidad = ((Number) vista.spnCantidad.getValue()).intValue();
      if (cantidad < 1) throw new IllegalArgumentException("Cantidad debe ser mayor que cero.");
      JSONObject producto = productos.getJSONObject(indice);
      int id = producto.getInt("id_producto");
      for (int i = 0; i < detalles.length(); i++)
        if (detalles.getJSONObject(i).getInt("id_producto") == id) {
          mensaje("El producto ya está agregado. Quítelo y agréguelo con la cantidad deseada.");
          return;
        }
      String precio = producto.get("precio_venta").toString();
      if (ventaActual != null)
        for (Object o : ventaActual.getJSONArray("detalles")) {
          JSONObject d = (JSONObject) o;
          if (d.getInt("id_producto") == id) precio = d.get("precio_unitario").toString();
        }
      detalles.put(
          new JSONObject()
              .put("id_producto", id)
              .put("producto_nombre", producto.getString("nombre"))
              .put("cantidad", cantidad)
              .put("precio_unitario", precio));
      mostrarDetalle();
    } catch (Exception e) {
      mensaje("Revise la cantidad: " + e.getMessage());
    }
  }

  private void mostrarDetalle() {
    tablaDetalle.setRowCount(0);
    BigDecimal total = BigDecimal.ZERO;
    for (int i = 0; i < detalles.length(); i++) {
      JSONObject d = detalles.getJSONObject(i);
      BigDecimal precio = new BigDecimal(d.get("precio_unitario").toString());
      BigDecimal subtotal = precio.multiply(BigDecimal.valueOf(d.getInt("cantidad")));
      total = total.add(subtotal);
      tablaDetalle.addRow(
          new Object[] {
            d.optString("producto_nombre"),
            d.getInt("cantidad"),
            precio.setScale(2),
            subtotal.setScale(2)
          });
    }
    vista.lblTotal.setText("Total: Q" + total.setScale(2));
  }

  private void guardar(boolean editar) {
    if (editar != (ventaActual != null)) {
      mensaje("Seleccione una venta o pulse Nueva venta.");
      return;
    }
    int c = vista.cmbCliente.getSelectedIndex(),
        v = vista.cmbVendedor.getSelectedIndex(),
        s = idSucursal;
    if (c < 0 || v < 0 || s < 0 || detalles.isEmpty()) {
      mensaje("Seleccione cliente, vendedor con sucursal y agregue productos.");
      return;
    }
    JSONArray lineas = new JSONArray();
    for (Object o : detalles) {
      JSONObject d = (JSONObject) o;
      lineas.put(
          new JSONObject()
              .put("id_producto", d.getInt("id_producto"))
              .put("cantidad", d.getInt("cantidad")));
    }
    JSONObject envio =
        new JSONObject()
            .put("id_cliente", clientes.getJSONObject(c).getInt("id_cliente"))
            .put("id_vendedor", vendedores.getJSONObject(v).getInt("id_usuario"))
            .put("id_sucursal", idSucursal)
            .put(
                "id_cajero",
                ApiClient.usuarioActual > 0 ? ApiClient.usuarioActual : JSONObject.NULL)
            .put("metodo_pago", vista.cmbMetodoPago.getSelectedItem())
            .put("estado", vista.cmbEstado.getSelectedItem())
            .put("detalles", lineas);
    String ruta = ApiClient.url("ventas") + (editar ? "/" + ventaActual.getInt("id_venta") : "");
    if (editar) envio.put("version", ventaActual.getInt("version"));
    ejecutar(
        () ->
            respuesta(
                editar
                    ? ApiClient.put(ruta, envio.toString())
                    : ApiClient.post(ruta, envio.toString())),
        r -> {
          limpiar();
          mensaje("Venta guardada en MySQL. El servidor calculó el total y actualizó el stock.");
          cargarCatalogos();
        });
  }

  private void cargarHistorial(boolean abrir) {
    vista.lblResultadosVentas.setText("Consultando…");
    ejecutar(
        () -> new JSONObject().put("data", lista("ventas")),
        r -> {
          vista.tblVentas.clearSelection();
          tablaVentas.setRowCount(0);
          for (Object o : r.getJSONArray("data")) {
            JSONObject v = (JSONObject) o;
            tablaVentas.addRow(
                new Object[] {
                  v.getInt("id_venta"),
                  v.optString("fecha_hora"),
                  v.optString("cliente_nombre"),
                  v.optString("vendedor_nombre"),
                  v.optString("sucursal_nombre"),
                  v.optString("metodo_pago"),
                  v.optString("estado"),
                  v.get("total")
                });
          }
          vista.lblResultadosVentas.setText(tablaVentas.getRowCount() + " ventas encontradas");
          if (abrir) vista.mostrarHistorial();
        });
  }

  private void seleccionarVenta() {
    int fila = vista.tblVentas.getSelectedRow();
    if (fila < 0) return;
    int id =
        ((Number) tablaVentas.getValueAt(vista.tblVentas.convertRowIndexToModel(fila), 0))
            .intValue();
    ejecutar(
        () ->
            catalogos()
                .put(
                    "venta",
                    respuesta(ApiClient.get(ApiClient.url("ventas/") + id)).getJSONObject("data")),
        r -> {
          aplicarCatalogos(r);
          ventaActual = r.getJSONObject("venta");
          cargando = true;
          elegir(vista.cmbCliente, clientes, "id_cliente", ventaActual.optInt("id_cliente", -1));
          elegir(
              vista.cmbVendedor, vendedores, "id_usuario", ventaActual.optInt("id_vendedor", -1));
          mostrarSucursal(ventaActual.optInt("id_sucursal", -1));
          cargando = false;
          vista.cmbMetodoPago.setSelectedItem(ventaActual.getString("metodo_pago"));
          vista.cmbEstado.setSelectedItem(ventaActual.getString("estado"));
          detalles = new JSONArray(ventaActual.getJSONArray("detalles").toString());
          mostrarDetalle();
          estado();
        });
  }

  private void eliminar() {
    if (ventaActual == null) return;
    if (JOptionPane.showConfirmDialog(
            vista,
            "¿Eliminar venta y detalle? Se devolverá el stock si estaba completada.",
            "Confirmar",
            JOptionPane.YES_NO_OPTION)
        != JOptionPane.YES_OPTION) return;
    String ruta =
        ApiClient.url("ventas/")
            + ventaActual.getInt("id_venta")
            + "?version="
            + ventaActual.getInt("version");
    ejecutar(
        () -> respuesta(ApiClient.delete(ruta)),
        r -> {
          limpiar();
          tablaVentas.setRowCount(0);
          mensaje("Venta eliminada.");
          cargarCatalogos();
        });
  }

  private void limpiar() {
    ventaActual = null;
    detalles = new JSONArray();
    mostrarDetalle();
    vista.tblVentas.clearSelection();
    vista.spnCantidad.setValue(1);
    vista.cmbEstado.setSelectedItem("COMPLETADA");
    estado();
  }

  private void mensaje(String texto) {
    JOptionPane.showMessageDialog(vista, texto);
  }
}
