package nexogest.vista;

/** Formulario editable desde Design de NetBeans. */
public class VentasView extends javax.swing.JPanel {
  public VentasView() {
    initComponents();
    nexogest.tema.TemaVisual.aplicar(this);
  }

  @SuppressWarnings("unchecked")
  // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
  private void initComponents() {
    lblEstadoListas = new javax.swing.JLabel();
    lblEstadoListas.setText("Consultando clientes, vendedores y productos…");
    lblEstadoListas.setForeground(new java.awt.Color(71, 85, 105));
    lblEstadoListas.setFont(new java.awt.Font("Segoe UI", 0, 12));
    btnActualizarListas = new javax.swing.JButton();
    btnActualizarListas.setText("Actualizar listas");
    btnActualizarListas.setBackground(new java.awt.Color(67, 56, 202));
    btnActualizarListas.setForeground(new java.awt.Color(255, 255, 255));
    btnActualizarListas.setFocusPainted(false);
    lblTitulo = new javax.swing.JLabel();
    pCabecera = new javax.swing.JPanel();
    lblCliente = new javax.swing.JLabel();
    lblVendedor = new javax.swing.JLabel();
    lblSucursal = new javax.swing.JLabel();
    lblMetodo = new javax.swing.JLabel();
    lblEstado = new javax.swing.JLabel();
    cmbCliente = new javax.swing.JComboBox<>();
    cmbVendedor = new javax.swing.JComboBox<>();
    txtSucursal = new javax.swing.JTextField();
    txtSucursal.setEditable(false);
    txtSucursal.setToolTipText("Sucursal asignada al vendedor seleccionado");
    cmbMetodoPago = new javax.swing.JComboBox<>();
    cmbEstado = new javax.swing.JComboBox<>();
    pProducto = new javax.swing.JPanel();
    cmbProducto = new javax.swing.JComboBox<>();
    spnCantidad = new javax.swing.JSpinner();
    lblProducto = new javax.swing.JLabel();
    lblCantidad = new javax.swing.JLabel();
    btnAgregarDetalle = new javax.swing.JButton();
    btnQuitarDetalle = new javax.swing.JButton();
    scrollDetalle = new javax.swing.JScrollPane();
    tblDetalle = new javax.swing.JTable();
    lblTotal = new javax.swing.JLabel();
    pAcciones = new javax.swing.JPanel();
    btnNuevaVenta = new javax.swing.JButton();
    btnRegistrarVenta = new javax.swing.JButton();
    btnActualizarVenta = new javax.swing.JButton();
    btnCargarVentas = new javax.swing.JButton();
    btnEliminarVenta = new javax.swing.JButton();
    this.setBackground(new java.awt.Color(245, 247, 251));
    lblTitulo.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/ventas.png")));
    lblTitulo.setIconTextGap(12);
    lblTitulo.setText("GESTIÓN DE VENTAS");
    lblTitulo.setForeground(new java.awt.Color(30, 41, 59));
    lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblTitulo.setHorizontalAlignment(0);
    pCabecera.setBackground(new java.awt.Color(245, 247, 251));
    lblCliente.setText("Cliente:");
    lblCliente.setForeground(new java.awt.Color(30, 41, 59));
    lblCliente.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCliente.setHorizontalAlignment(2);
    lblVendedor.setText("Vendedor:");
    lblVendedor.setForeground(new java.awt.Color(30, 41, 59));
    lblVendedor.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblVendedor.setHorizontalAlignment(2);
    lblSucursal.setText("Sucursal:");
    lblSucursal.setForeground(new java.awt.Color(30, 41, 59));
    lblSucursal.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblSucursal.setHorizontalAlignment(2);
    lblMetodo.setText("Método de pago:");
    lblMetodo.setForeground(new java.awt.Color(30, 41, 59));
    lblMetodo.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblMetodo.setHorizontalAlignment(2);
    lblEstado.setText("Estado:");
    lblEstado.setForeground(new java.awt.Color(30, 41, 59));
    lblEstado.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblEstado.setHorizontalAlignment(2);
    cmbCliente.setBackground(new java.awt.Color(255, 255, 255));
    cmbCliente.setForeground(new java.awt.Color(30, 41, 59));
    cmbCliente.setFont(new java.awt.Font("Segoe UI", 0, 14));
    cmbCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
    cmbVendedor.setBackground(new java.awt.Color(255, 255, 255));
    cmbVendedor.setForeground(new java.awt.Color(30, 41, 59));
    cmbVendedor.setFont(new java.awt.Font("Segoe UI", 0, 14));
    cmbVendedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
    txtSucursal.setBackground(new java.awt.Color(255, 255, 255));
    txtSucursal.setForeground(new java.awt.Color(30, 41, 59));
    txtSucursal.setFont(new java.awt.Font("Segoe UI", 0, 14));
    cmbMetodoPago.setBackground(new java.awt.Color(255, 255, 255));
    cmbMetodoPago.setForeground(new java.awt.Color(30, 41, 59));
    cmbMetodoPago.setFont(new java.awt.Font("Segoe UI", 0, 14));
    cmbMetodoPago.setModel(
        new javax.swing.DefaultComboBoxModel<>(
            new String[] {"EFECTIVO", "TARJETA", "TRANSFERENCIA"}));
    cmbEstado.setBackground(new java.awt.Color(255, 255, 255));
    cmbEstado.setForeground(new java.awt.Color(30, 41, 59));
    cmbEstado.setFont(new java.awt.Font("Segoe UI", 0, 14));
    cmbEstado.setModel(
        new javax.swing.DefaultComboBoxModel<>(
            new String[] {"COMPLETADA", "PENDIENTE", "ANULADA"}));
    javax.swing.GroupLayout pCabeceraLayout = new javax.swing.GroupLayout(pCabecera);
    pCabecera.setLayout(pCabeceraLayout);
    pCabeceraLayout.setHorizontalGroup(
        pCabeceraLayout
            .createSequentialGroup()
            .addGroup(
                pCabeceraLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCliente, -2, -1, -2)
                    .addComponent(lblSucursal, -2, -1, -2)
                    .addComponent(lblEstado, -2, -1, -2))
            .addGap(12, 12, 12)
            .addGroup(
                pCabeceraLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbCliente, 100, 300, 32767)
                    .addComponent(txtSucursal, 100, 300, 32767)
                    .addComponent(cmbEstado, 100, 300, 32767))
            .addGap(24, 24, 24)
            .addGroup(
                pCabeceraLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblVendedor, -2, -1, -2)
                    .addComponent(lblMetodo, -2, -1, -2))
            .addGap(12, 12, 12)
            .addGroup(
                pCabeceraLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbVendedor, 100, 300, 32767)
                    .addComponent(cmbMetodoPago, 100, 300, 32767)));
    pCabeceraLayout.setVerticalGroup(
        pCabeceraLayout
            .createSequentialGroup()
            .addGroup(
                pCabeceraLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCliente, -2, 34, -2)
                    .addComponent(cmbCliente, -2, 34, -2)
                    .addComponent(lblVendedor, -2, 34, -2)
                    .addComponent(cmbVendedor, -2, 34, -2))
            .addGap(10, 10, 10)
            .addGroup(
                pCabeceraLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSucursal, -2, 34, -2)
                    .addComponent(txtSucursal, -2, 34, -2)
                    .addComponent(lblMetodo, -2, 34, -2)
                    .addComponent(cmbMetodoPago, -2, 34, -2))
            .addGap(10, 10, 10)
            .addGroup(
                pCabeceraLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEstado, -2, 34, -2)
                    .addComponent(cmbEstado, -2, 34, -2)));
    pProducto.setBackground(new java.awt.Color(245, 247, 251));
    cmbProducto.setBackground(new java.awt.Color(255, 255, 255));
    cmbProducto.setForeground(new java.awt.Color(30, 41, 59));
    cmbProducto.setFont(new java.awt.Font("Segoe UI", 0, 14));
    cmbProducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
    spnCantidad.setBackground(new java.awt.Color(255, 255, 255));
    spnCantidad.setForeground(new java.awt.Color(30, 41, 59));
    spnCantidad.setFont(new java.awt.Font("Segoe UI", 0, 14));
    spnCantidad.setModel(new javax.swing.SpinnerNumberModel(1, 1, 999, 1));
    lblProducto.setText("Producto:");
    lblProducto.setForeground(new java.awt.Color(30, 41, 59));
    lblProducto.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblProducto.setHorizontalAlignment(2);
    lblCantidad.setText("Cantidad:");
    lblCantidad.setForeground(new java.awt.Color(30, 41, 59));
    lblCantidad.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCantidad.setHorizontalAlignment(2);
    btnAgregarDetalle.setText("Agregar producto");
    btnAgregarDetalle.setBackground(new java.awt.Color(15, 118, 110));
    btnAgregarDetalle.setForeground(new java.awt.Color(255, 255, 255));
    btnAgregarDetalle.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnAgregarDetalle.setOpaque(true);
    btnAgregarDetalle.setFocusPainted(false);
    btnAgregarDetalle.setBorderPainted(false);
    btnQuitarDetalle.setText("Quitar producto");
    btnQuitarDetalle.setBackground(new java.awt.Color(67, 56, 202));
    btnQuitarDetalle.setForeground(new java.awt.Color(255, 255, 255));
    btnQuitarDetalle.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnQuitarDetalle.setOpaque(true);
    btnQuitarDetalle.setFocusPainted(false);
    btnQuitarDetalle.setBorderPainted(false);
    javax.swing.GroupLayout pProductoLayout = new javax.swing.GroupLayout(pProducto);
    pProducto.setLayout(pProductoLayout);
    pProductoLayout.setHorizontalGroup(
        pProductoLayout
            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(
                pProductoLayout
                    .createSequentialGroup()
                    .addComponent(lblProducto, -2, -1, -2)
                    .addGap(12, 12, 12)
                    .addComponent(cmbProducto, 100, 600, 32767)
                    .addGap(16, 16, 16)
                    .addComponent(lblCantidad, -2, -1, -2)
                    .addGap(12, 12, 12)
                    .addComponent(spnCantidad, -2, 80, -2))
            .addGroup(
                pProductoLayout
                    .createSequentialGroup()
                    .addGap(0, 0, 32767)
                    .addComponent(btnAgregarDetalle, -2, 190, -2)
                    .addGap(12, 12, 12)
                    .addComponent(btnQuitarDetalle, -2, 190, -2)));
    pProductoLayout.setVerticalGroup(
        pProductoLayout
            .createSequentialGroup()
            .addGroup(
                pProductoLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblProducto, -2, 36, -2)
                    .addComponent(cmbProducto, -2, 36, -2)
                    .addComponent(lblCantidad, -2, 36, -2)
                    .addComponent(spnCantidad, -2, 36, -2))
            .addGap(12, 12, 12)
            .addGroup(
                pProductoLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAgregarDetalle, -2, 36, -2)
                    .addComponent(btnQuitarDetalle, -2, 36, -2)));
    tblDetalle.setBackground(new java.awt.Color(255, 255, 255));
    tblDetalle.setForeground(new java.awt.Color(30, 41, 59));
    tblDetalle.setFont(new java.awt.Font("Segoe UI", 0, 14));
    tblDetalle.setRowHeight(30);
    tblDetalle.setSelectionBackground(new java.awt.Color(219, 234, 254));
    tblDetalle.setSelectionForeground(new java.awt.Color(30, 64, 175));
    tblDetalle.setGridColor(new java.awt.Color(226, 232, 240));
    tblDetalle.setShowVerticalLines(false);
    tblDetalle.setFillsViewportHeight(true);
    tblDetalle.setSelectionMode(0);
    tblDetalle.setModel(
        new javax.swing.table.DefaultTableModel(
            new Object[0][4],
            new String[] {"Producto", "Cantidad", "Precio unitario", "Subtotal"}) {
          public boolean isCellEditable(int row, int column) {
            return false;
          }
        });
    scrollDetalle.setViewportView(tblDetalle);
    lblTotal.setText("Total: Q0.00");
    lblTotal.setForeground(new java.awt.Color(30, 41, 59));
    lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblTotal.setHorizontalAlignment(4);
    pAcciones.setBackground(new java.awt.Color(245, 247, 251));
    btnNuevaVenta.setText("Nueva venta");
    btnNuevaVenta.setBackground(new java.awt.Color(67, 56, 202));
    btnNuevaVenta.setForeground(new java.awt.Color(255, 255, 255));
    btnNuevaVenta.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnNuevaVenta.setOpaque(true);
    btnNuevaVenta.setFocusPainted(false);
    btnNuevaVenta.setBorderPainted(false);
    btnRegistrarVenta.setText("Registrar venta");
    btnRegistrarVenta.setBackground(new java.awt.Color(15, 118, 110));
    btnRegistrarVenta.setForeground(new java.awt.Color(255, 255, 255));
    btnRegistrarVenta.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnRegistrarVenta.setOpaque(true);
    btnRegistrarVenta.setFocusPainted(false);
    btnRegistrarVenta.setBorderPainted(false);
    btnActualizarVenta.setText("Actualizar venta");
    btnActualizarVenta.setBackground(new java.awt.Color(67, 56, 202));
    btnActualizarVenta.setForeground(new java.awt.Color(255, 255, 255));
    btnActualizarVenta.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnActualizarVenta.setOpaque(true);
    btnActualizarVenta.setFocusPainted(false);
    btnActualizarVenta.setBorderPainted(false);
    btnCargarVentas.setText("Cargar ventas");
    btnCargarVentas.setBackground(new java.awt.Color(67, 56, 202));
    btnCargarVentas.setForeground(new java.awt.Color(255, 255, 255));
    btnCargarVentas.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnCargarVentas.setOpaque(true);
    btnCargarVentas.setFocusPainted(false);
    btnCargarVentas.setBorderPainted(false);
    btnEliminarVenta.setText("Eliminar venta");
    btnEliminarVenta.setBackground(new java.awt.Color(185, 28, 28));
    btnEliminarVenta.setForeground(new java.awt.Color(255, 255, 255));
    btnEliminarVenta.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnEliminarVenta.setOpaque(true);
    btnEliminarVenta.setFocusPainted(false);
    btnEliminarVenta.setBorderPainted(false);
    javax.swing.GroupLayout pAccionesLayout = new javax.swing.GroupLayout(pAcciones);
    pAcciones.setLayout(pAccionesLayout);
    pAccionesLayout.setHorizontalGroup(
        pAccionesLayout
            .createSequentialGroup()
            .addGap(0, 0, 32767)
            .addComponent(btnNuevaVenta, -2, 170, -2)
            .addGap(16, 16, 16)
            .addComponent(btnRegistrarVenta, -2, 170, -2)
            .addGap(16, 16, 16)
            .addComponent(btnActualizarVenta, -2, 170, -2)
            .addGap(16, 16, 16)
            .addComponent(btnCargarVentas, -2, 170, -2)
            .addGap(16, 16, 16)
            .addComponent(btnEliminarVenta, -2, 170, -2)
            .addGap(0, 0, 32767));
    pAccionesLayout.setVerticalGroup(
        pAccionesLayout
            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnNuevaVenta, -2, 38, -2)
            .addComponent(btnRegistrarVenta, -2, 38, -2)
            .addComponent(btnActualizarVenta, -2, 38, -2)
            .addComponent(btnCargarVentas, -2, 38, -2)
            .addComponent(btnEliminarVenta, -2, 38, -2));
    javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(this);
    this.setLayout(formLayout);
    formLayout.setHorizontalGroup(
        formLayout
            .createSequentialGroup()
            .addGap(24, 24, 24)
            .addGroup(
                formLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, 0, 1000, 32767)
                    .addGroup(
                        formLayout
                            .createSequentialGroup()
                            .addComponent(lblEstadoListas, 0, 600, 32767)
                            .addGap(10, 10, 10)
                            .addComponent(btnActualizarListas, -2, 160, -2))
                    .addComponent(pCabecera, 0, 1000, 32767)
                    .addComponent(pProducto, 0, 1000, 32767)
                    .addComponent(scrollDetalle, 0, 1000, 32767)
                    .addComponent(lblTotal, 0, 1000, 32767)
                    .addComponent(pAcciones, 0, 1000, 32767))
            .addGap(24, 24, 24));
    formLayout.setVerticalGroup(
        formLayout
            .createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(
                formLayout
                    .createSequentialGroup()
                    .addComponent(lblTitulo, -2, 44, -2)
                    .addGap(18, 18, 18)
                    .addGroup(
                        formLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblEstadoListas, -2, 32, -2)
                            .addComponent(btnActualizarListas, -2, 32, -2))
                    .addGap(10, 10, 10)
                    .addComponent(pCabecera, -2, -1, -2)
                    .addGap(18, 18, 18)
                    .addComponent(pProducto, -2, -1, -2)
                    .addGap(16, 16, 16)
                    .addComponent(scrollDetalle, 60, 155, 32767)
                    .addGap(8, 8, 8)
                    .addComponent(lblTotal, -2, 24, -2)
                    .addGap(12, 12, 12)
                    .addComponent(pAcciones, -2, -1, -2))
            .addGap(32, 32, 32));
  } // </editor-fold>//GEN-END:initComponents

  // Formulario de historial independiente, también editable en Design.
  private final HistorialVentasView historial = new HistorialVentasView();
  public final javax.swing.JTable tblVentas = historial.tblVentas;
  public final javax.swing.JTextField txtBuscarVentas = historial.txtBuscar;
  public final javax.swing.JButton btnBuscarVentas = historial.btnBuscar;
  public final javax.swing.JButton btnLimpiarBusquedaVentas = historial.btnLimpiarBusqueda;
  public final javax.swing.JLabel lblResultadosVentas = historial.lblResultados;

  public void mostrarHistorial() {
    javax.swing.JDialog dialogo =
        new javax.swing.JDialog(
            javax.swing.SwingUtilities.getWindowAncestor(this),
            "Historial de ventas",
            java.awt.Dialog.ModalityType.APPLICATION_MODAL);
    java.awt.event.ActionListener abrir =
        e -> {
          if (tblVentas.getSelectedRow() < 0)
            javax.swing.JOptionPane.showMessageDialog(dialogo, "Seleccione una venta.");
          else dialogo.dispose();
        };
    java.awt.event.ActionListener cerrar = e -> dialogo.dispose();
    historial.btnAbrir.addActionListener(abrir);
    historial.btnCerrar.addActionListener(cerrar);
    dialogo.setContentPane(historial);
    nexogest.tema.TemaVisual.aplicar(dialogo);
    dialogo.pack();
    java.awt.Rectangle pantalla = getGraphicsConfiguration().getBounds();
    dialogo.setSize(Math.min(1100, pantalla.width - 80), Math.min(520, pantalla.height - 100));
    dialogo.setLocationRelativeTo(this);
    try {
      dialogo.setVisible(true);
    } finally {
      historial.btnAbrir.removeActionListener(abrir);
      historial.btnCerrar.removeActionListener(cerrar);
      dialogo.dispose();
    }
  }

  // Variables declaration - do not modify//GEN-BEGIN:variables
  public javax.swing.JLabel lblTitulo;
  public javax.swing.JPanel pCabecera;
  public javax.swing.JLabel lblCliente;
  public javax.swing.JLabel lblVendedor;
  public javax.swing.JLabel lblSucursal;
  public javax.swing.JLabel lblMetodo;
  public javax.swing.JLabel lblEstado;
  public javax.swing.JComboBox<String> cmbCliente;
  public javax.swing.JComboBox<String> cmbVendedor;
  public javax.swing.JTextField txtSucursal;
  public javax.swing.JComboBox<String> cmbMetodoPago;
  public javax.swing.JComboBox<String> cmbEstado;
  public javax.swing.JPanel pProducto;
  public javax.swing.JComboBox<String> cmbProducto;
  public javax.swing.JSpinner spnCantidad;
  public javax.swing.JLabel lblProducto;
  public javax.swing.JLabel lblCantidad;
  public javax.swing.JButton btnAgregarDetalle;
  public javax.swing.JButton btnQuitarDetalle;
  public javax.swing.JScrollPane scrollDetalle;
  public javax.swing.JTable tblDetalle;
  public javax.swing.JLabel lblTotal;
  public javax.swing.JPanel pAcciones;
  public javax.swing.JButton btnNuevaVenta;
  public javax.swing.JButton btnRegistrarVenta;
  public javax.swing.JButton btnActualizarVenta;
  public javax.swing.JButton btnCargarVentas;
  public javax.swing.JButton btnEliminarVenta;
  public javax.swing.JButton btnActualizarListas;
  public javax.swing.JLabel lblEstadoListas;
  // End of variables declaration//GEN-END:variables
}
