package nexogest.vista;

/** Formulario editable desde Design de NetBeans. */
public class ProductosView extends javax.swing.JPanel {
  public ProductosView() {
    initComponents();
    nexogest.tema.TemaVisual.aplicar(this);
  }

  @SuppressWarnings("unchecked")
  // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
  private void initComponents() {
    lblResultados = new javax.swing.JLabel();
    lblResultados.setText("Pulsa Cargar para consultar los datos");
    lblResultados.setForeground(new java.awt.Color(71, 85, 105));
    lblResultados.setFont(new java.awt.Font("Segoe UI", 0, 12));
    btnLimpiarBusqueda = new javax.swing.JButton();
    btnLimpiarBusqueda.setText("Limpiar búsqueda");
    btnLimpiarBusqueda.setFocusPainted(false);
    btnBuscar = new javax.swing.JButton();
    btnBuscar.setText("Buscar");
    btnBuscar.setBackground(new java.awt.Color(67, 56, 202));
    btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
    btnBuscar.setFocusPainted(false);
    txtBuscar = new javax.swing.JTextField();
    txtBuscar.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtBuscar.setToolTipText("Buscar por ID, nombre u otros datos");
    lblTitulo = new javax.swing.JLabel();
    pFormulario = new javax.swing.JPanel();
    lblCampo0 = new javax.swing.JLabel();
    lblCampo1 = new javax.swing.JLabel();
    lblCampo2 = new javax.swing.JLabel();
    lblCampo3 = new javax.swing.JLabel();
    txtIdProducto = new javax.swing.JTextField();
    txtNombreProducto = new javax.swing.JTextField();
    txtPrecioProducto = new javax.swing.JTextField();
    txtStockProducto = new javax.swing.JTextField();
    btnNuevoProducto = new javax.swing.JButton();
    btnAgregarProducto = new javax.swing.JButton();
    btnEditarProducto = new javax.swing.JButton();
    btnCargarProductos = new javax.swing.JButton();
    btnEliminarProducto = new javax.swing.JButton();
    jScrollPane1 = new javax.swing.JScrollPane();
    tblProductos = new javax.swing.JTable();
    this.setBackground(new java.awt.Color(245, 247, 251));
    lblTitulo.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/productos.png")));
    lblTitulo.setIconTextGap(12);
    lblTitulo.setText("GESTIÓN DE PRODUCTOS");
    lblTitulo.setForeground(new java.awt.Color(30, 41, 59));
    lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblTitulo.setHorizontalAlignment(0);
    pFormulario.setBackground(new java.awt.Color(245, 247, 251));
    lblCampo0.setText("ID:");
    lblCampo0.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo0.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo0.setHorizontalAlignment(2);
    lblCampo1.setText("Nombre:");
    lblCampo1.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo1.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo1.setHorizontalAlignment(2);
    lblCampo2.setText("Precio:");
    lblCampo2.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo2.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo2.setHorizontalAlignment(2);
    lblCampo3.setText("Stock:");
    lblCampo3.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo3.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo3.setHorizontalAlignment(2);
    txtIdProducto.setBackground(new java.awt.Color(255, 255, 255));
    txtIdProducto.setForeground(new java.awt.Color(30, 41, 59));
    txtIdProducto.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtIdProducto.addActionListener(this::txtIdProductoActionPerformed);
    txtNombreProducto.setBackground(new java.awt.Color(255, 255, 255));
    txtNombreProducto.setForeground(new java.awt.Color(30, 41, 59));
    txtNombreProducto.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtPrecioProducto.setBackground(new java.awt.Color(255, 255, 255));
    txtPrecioProducto.setForeground(new java.awt.Color(30, 41, 59));
    txtPrecioProducto.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtPrecioProducto.addActionListener(this::txtPrecioProductoActionPerformed);
    txtStockProducto.setBackground(new java.awt.Color(255, 255, 255));
    txtStockProducto.setForeground(new java.awt.Color(30, 41, 59));
    txtStockProducto.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtStockProducto.addActionListener(this::txtStockProductoActionPerformed);
    btnNuevoProducto.setText("Nuevo");
    btnNuevoProducto.setBackground(new java.awt.Color(67, 56, 202));
    btnNuevoProducto.setForeground(new java.awt.Color(255, 255, 255));
    btnNuevoProducto.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnNuevoProducto.setOpaque(true);
    btnNuevoProducto.setFocusPainted(false);
    btnNuevoProducto.setBorderPainted(false);
    btnAgregarProducto.setText("Guardar producto");
    btnAgregarProducto.setBackground(new java.awt.Color(15, 118, 110));
    btnAgregarProducto.setForeground(new java.awt.Color(255, 255, 255));
    btnAgregarProducto.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnAgregarProducto.setOpaque(true);
    btnAgregarProducto.setFocusPainted(false);
    btnAgregarProducto.setBorderPainted(false);
    btnAgregarProducto.addActionListener(this::btnAgregarProductoActionPerformed);
    btnEditarProducto.setText("Editar");
    btnEditarProducto.setBackground(new java.awt.Color(67, 56, 202));
    btnEditarProducto.setForeground(new java.awt.Color(255, 255, 255));
    btnEditarProducto.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnEditarProducto.setOpaque(true);
    btnEditarProducto.setFocusPainted(false);
    btnEditarProducto.setBorderPainted(false);
    btnCargarProductos.setText("Cargar");
    btnCargarProductos.setBackground(new java.awt.Color(67, 56, 202));
    btnCargarProductos.setForeground(new java.awt.Color(255, 255, 255));
    btnCargarProductos.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnCargarProductos.setOpaque(true);
    btnCargarProductos.setFocusPainted(false);
    btnCargarProductos.setBorderPainted(false);
    btnCargarProductos.addActionListener(this::btnCargarProductosActionPerformed);
    btnEliminarProducto.setText("Eliminar");
    btnEliminarProducto.setBackground(new java.awt.Color(185, 28, 28));
    btnEliminarProducto.setForeground(new java.awt.Color(255, 255, 255));
    btnEliminarProducto.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnEliminarProducto.setOpaque(true);
    btnEliminarProducto.setFocusPainted(false);
    btnEliminarProducto.setBorderPainted(false);
    btnEliminarProducto.addActionListener(this::btnEliminarProductoActionPerformed);
    javax.swing.GroupLayout pFormularioLayout = new javax.swing.GroupLayout(pFormulario);
    pFormulario.setLayout(pFormularioLayout);
    pFormularioLayout.setHorizontalGroup(
        pFormularioLayout
            .createSequentialGroup()
            .addGroup(
                pFormularioLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCampo0, -2, -1, -2)
                    .addComponent(lblCampo1, -2, -1, -2)
                    .addComponent(lblCampo2, -2, -1, -2)
                    .addComponent(lblCampo3, -2, -1, -2))
            .addGap(16, 16, 16)
            .addGroup(
                pFormularioLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtIdProducto, 120, 450, 32767)
                    .addComponent(txtNombreProducto, 120, 450, 32767)
                    .addComponent(txtPrecioProducto, 120, 450, 32767)
                    .addComponent(txtStockProducto, 120, 450, 32767))
            .addGap(24, 24, 24)
            .addGroup(
                pFormularioLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnNuevoProducto, -2, 190, -2)
                    .addComponent(btnAgregarProducto, -2, 190, -2)
                    .addComponent(btnEditarProducto, -2, 190, -2)
                    .addComponent(btnCargarProductos, -2, 190, -2)
                    .addComponent(btnEliminarProducto, -2, 190, -2)));
    pFormularioLayout.setVerticalGroup(
        pFormularioLayout
            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(
                pFormularioLayout
                    .createSequentialGroup()
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo0, -2, 36, -2)
                            .addComponent(txtIdProducto, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo1, -2, 36, -2)
                            .addComponent(txtNombreProducto, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo2, -2, 36, -2)
                            .addComponent(txtPrecioProducto, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo3, -2, 36, -2)
                            .addComponent(txtStockProducto, -2, 36, -2))
                    .addGap(10, 10, 10))
            .addGroup(
                pFormularioLayout
                    .createSequentialGroup()
                    .addComponent(btnNuevoProducto, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnAgregarProducto, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnEditarProducto, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnCargarProductos, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnEliminarProducto, -2, 36, -2)));
    tblProductos.setBackground(new java.awt.Color(255, 255, 255));
    tblProductos.setForeground(new java.awt.Color(30, 41, 59));
    tblProductos.setFont(new java.awt.Font("Segoe UI", 0, 14));
    tblProductos.setRowHeight(30);
    tblProductos.setSelectionBackground(new java.awt.Color(219, 234, 254));
    tblProductos.setSelectionForeground(new java.awt.Color(30, 64, 175));
    tblProductos.setGridColor(new java.awt.Color(226, 232, 240));
    tblProductos.setShowVerticalLines(false);
    tblProductos.setFillsViewportHeight(true);
    tblProductos.setSelectionMode(0);
    tblProductos.setModel(
        new javax.swing.table.DefaultTableModel(
            new Object[0][4], new String[] {"ID", "Nombre", "Precio", "Stock"}) {
          public boolean isCellEditable(int row, int column) {
            return false;
          }
        });
    jScrollPane1.setViewportView(tblProductos);
    javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(this);
    this.setLayout(formLayout);
    formLayout.setHorizontalGroup(
        formLayout
            .createSequentialGroup()
            .addGap(24, 24, 24)
            .addGroup(
                formLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, 0, 900, 32767)
                    .addComponent(pFormulario, 0, 900, 32767)
                    .addGroup(
                        formLayout
                            .createSequentialGroup()
                            .addComponent(txtBuscar, 100, 400, 32767)
                            .addGap(12, 12, 12)
                            .addComponent(btnBuscar, -2, 110, -2)
                            .addGap(10, 10, 10)
                            .addComponent(btnLimpiarBusqueda, -2, 160, -2))
                    .addComponent(lblResultados, 0, -1, 32767)
                    .addComponent(jScrollPane1, 0, 900, 32767))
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
                    .addComponent(pFormulario, -2, -1, -2)
                    .addGap(20, 20, 20)
                    .addGroup(
                        formLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtBuscar, -2, 36, -2)
                            .addComponent(btnBuscar, -2, 36, -2)
                            .addComponent(btnLimpiarBusqueda, -2, 36, -2))
                    .addGap(6, 6, 6)
                    .addComponent(lblResultados, -2, 22, -2)
                    .addGap(10, 10, 10)
                    .addComponent(jScrollPane1, 80, 210, 32767))
            .addGap(32, 32, 32));
  } // </editor-fold>//GEN-END:initComponents

  private void txtIdProductoActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtIdProductoActionPerformed
  } // GEN-LAST:event_txtIdProductoActionPerformed

  private void txtPrecioProductoActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtPrecioProductoActionPerformed
  } // GEN-LAST:event_txtPrecioProductoActionPerformed

  private void txtStockProductoActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtStockProductoActionPerformed
  } // GEN-LAST:event_txtStockProductoActionPerformed

  private void btnAgregarProductoActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnAgregarProductoActionPerformed
  } // GEN-LAST:event_btnAgregarProductoActionPerformed

  private void btnCargarProductosActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnCargarProductosActionPerformed
  } // GEN-LAST:event_btnCargarProductosActionPerformed

  private void btnEliminarProductoActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnEliminarProductoActionPerformed
  } // GEN-LAST:event_btnEliminarProductoActionPerformed

  private void btnSalirProductoActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnSalirProductoActionPerformed
  } // GEN-LAST:event_btnSalirProductoActionPerformed

  // Variables declaration - do not modify//GEN-BEGIN:variables
  public javax.swing.JLabel lblTitulo;
  public javax.swing.JPanel pFormulario;
  public javax.swing.JLabel lblCampo0;
  public javax.swing.JLabel lblCampo1;
  public javax.swing.JLabel lblCampo2;
  public javax.swing.JLabel lblCampo3;
  public javax.swing.JTextField txtIdProducto;
  public javax.swing.JTextField txtNombreProducto;
  public javax.swing.JTextField txtPrecioProducto;
  public javax.swing.JTextField txtStockProducto;
  public javax.swing.JButton btnNuevoProducto;
  public javax.swing.JButton btnAgregarProducto;
  public javax.swing.JButton btnEditarProducto;
  public javax.swing.JButton btnCargarProductos;
  public javax.swing.JButton btnEliminarProducto;
  public javax.swing.JScrollPane jScrollPane1;
  public javax.swing.JTable tblProductos;
  public javax.swing.JTextField txtBuscar;
  public javax.swing.JButton btnBuscar;
  public javax.swing.JButton btnLimpiarBusqueda;
  public javax.swing.JLabel lblResultados;
  // End of variables declaration//GEN-END:variables
}
