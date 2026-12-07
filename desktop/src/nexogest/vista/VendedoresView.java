package nexogest.vista;

/** Formulario editable desde Design de NetBeans. */
public class VendedoresView extends javax.swing.JPanel {
  public VendedoresView() {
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
    lblCampo4 = new javax.swing.JLabel();
    lblCampo5 = new javax.swing.JLabel();
    txtCodigoVendedor = new javax.swing.JTextField();
    txtNombreVendedor = new javax.swing.JTextField();
    txtApellidoVendedor = new javax.swing.JTextField();
    txtTelefonoVendedor = new javax.swing.JTextField();
    txtCorreoVendedor = new javax.swing.JTextField();
    cmbSucursalVendedor = new javax.swing.JComboBox<>();
    btnNuevoVendedor = new javax.swing.JButton();
    btnAgregarVendedor = new javax.swing.JButton();
    btnEditarVendedor = new javax.swing.JButton();
    btnCargarVendedores = new javax.swing.JButton();
    btnEliminarVendedor = new javax.swing.JButton();
    jScrollPane1 = new javax.swing.JScrollPane();
    tblVendedores = new javax.swing.JTable();
    this.setBackground(new java.awt.Color(245, 247, 251));
    lblTitulo.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/vendedores.png")));
    lblTitulo.setIconTextGap(12);
    lblTitulo.setText("GESTIÓN DE VENDEDORES");
    lblTitulo.setForeground(new java.awt.Color(30, 41, 59));
    lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblTitulo.setHorizontalAlignment(0);
    pFormulario.setBackground(new java.awt.Color(245, 247, 251));
    lblCampo0.setText("Código:");
    lblCampo0.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo0.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo0.setHorizontalAlignment(2);
    lblCampo1.setText("Nombre:");
    lblCampo1.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo1.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo1.setHorizontalAlignment(2);
    lblCampo2.setText("Apellido:");
    lblCampo2.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo2.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo2.setHorizontalAlignment(2);
    lblCampo3.setText("Teléfono:");
    lblCampo3.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo3.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo3.setHorizontalAlignment(2);
    lblCampo4.setText("Correo:");
    lblCampo4.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo4.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo4.setHorizontalAlignment(2);
    lblCampo5.setText("Sucursal:");
    lblCampo5.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo5.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo5.setHorizontalAlignment(2);
    txtCodigoVendedor.setBackground(new java.awt.Color(255, 255, 255));
    txtCodigoVendedor.setForeground(new java.awt.Color(30, 41, 59));
    txtCodigoVendedor.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtCodigoVendedor.addActionListener(this::txtCodigoVendedorActionPerformed);
    txtNombreVendedor.setBackground(new java.awt.Color(255, 255, 255));
    txtNombreVendedor.setForeground(new java.awt.Color(30, 41, 59));
    txtNombreVendedor.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtNombreVendedor.addActionListener(this::txtNombreVendedorActionPerformed);
    txtApellidoVendedor.setBackground(new java.awt.Color(255, 255, 255));
    txtApellidoVendedor.setForeground(new java.awt.Color(30, 41, 59));
    txtApellidoVendedor.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtApellidoVendedor.addActionListener(this::txtApellidoVendedorActionPerformed);
    txtTelefonoVendedor.setBackground(new java.awt.Color(255, 255, 255));
    txtTelefonoVendedor.setForeground(new java.awt.Color(30, 41, 59));
    txtTelefonoVendedor.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtTelefonoVendedor.addActionListener(this::txtTelefonoVendedorActionPerformed);
    txtCorreoVendedor.setBackground(new java.awt.Color(255, 255, 255));
    txtCorreoVendedor.setForeground(new java.awt.Color(30, 41, 59));
    txtCorreoVendedor.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtCorreoVendedor.addActionListener(this::txtCorreoVendedorActionPerformed);
    cmbSucursalVendedor.setBackground(new java.awt.Color(255, 255, 255));
    cmbSucursalVendedor.setForeground(new java.awt.Color(30, 41, 59));
    cmbSucursalVendedor.setFont(new java.awt.Font("Segoe UI", 0, 14));
    cmbSucursalVendedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
    btnNuevoVendedor.setText("Nuevo");
    btnNuevoVendedor.setBackground(new java.awt.Color(67, 56, 202));
    btnNuevoVendedor.setForeground(new java.awt.Color(255, 255, 255));
    btnNuevoVendedor.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnNuevoVendedor.setOpaque(true);
    btnNuevoVendedor.setFocusPainted(false);
    btnNuevoVendedor.setBorderPainted(false);
    btnAgregarVendedor.setText("Guardar vendedor");
    btnAgregarVendedor.setBackground(new java.awt.Color(15, 118, 110));
    btnAgregarVendedor.setForeground(new java.awt.Color(255, 255, 255));
    btnAgregarVendedor.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnAgregarVendedor.setOpaque(true);
    btnAgregarVendedor.setFocusPainted(false);
    btnAgregarVendedor.setBorderPainted(false);
    btnAgregarVendedor.addActionListener(this::btnAgregarVendedorActionPerformed);
    btnEditarVendedor.setText("Editar");
    btnEditarVendedor.setBackground(new java.awt.Color(67, 56, 202));
    btnEditarVendedor.setForeground(new java.awt.Color(255, 255, 255));
    btnEditarVendedor.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnEditarVendedor.setOpaque(true);
    btnEditarVendedor.setFocusPainted(false);
    btnEditarVendedor.setBorderPainted(false);
    btnCargarVendedores.setText("Cargar");
    btnCargarVendedores.setBackground(new java.awt.Color(67, 56, 202));
    btnCargarVendedores.setForeground(new java.awt.Color(255, 255, 255));
    btnCargarVendedores.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnCargarVendedores.setOpaque(true);
    btnCargarVendedores.setFocusPainted(false);
    btnCargarVendedores.setBorderPainted(false);
    btnCargarVendedores.addActionListener(this::btnCargarVendedoresActionPerformed);
    btnEliminarVendedor.setText("Eliminar");
    btnEliminarVendedor.setBackground(new java.awt.Color(185, 28, 28));
    btnEliminarVendedor.setForeground(new java.awt.Color(255, 255, 255));
    btnEliminarVendedor.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnEliminarVendedor.setOpaque(true);
    btnEliminarVendedor.setFocusPainted(false);
    btnEliminarVendedor.setBorderPainted(false);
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
                    .addComponent(lblCampo3, -2, -1, -2)
                    .addComponent(lblCampo4, -2, -1, -2)
                    .addComponent(lblCampo5, -2, -1, -2))
            .addGap(16, 16, 16)
            .addGroup(
                pFormularioLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtCodigoVendedor, 120, 450, 32767)
                    .addComponent(txtNombreVendedor, 120, 450, 32767)
                    .addComponent(txtApellidoVendedor, 120, 450, 32767)
                    .addComponent(txtTelefonoVendedor, 120, 450, 32767)
                    .addComponent(txtCorreoVendedor, 120, 450, 32767)
                    .addComponent(cmbSucursalVendedor, 120, 450, 32767))
            .addGap(24, 24, 24)
            .addGroup(
                pFormularioLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnNuevoVendedor, -2, 190, -2)
                    .addComponent(btnAgregarVendedor, -2, 190, -2)
                    .addComponent(btnEditarVendedor, -2, 190, -2)
                    .addComponent(btnCargarVendedores, -2, 190, -2)
                    .addComponent(btnEliminarVendedor, -2, 190, -2)));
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
                            .addComponent(txtCodigoVendedor, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo1, -2, 36, -2)
                            .addComponent(txtNombreVendedor, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo2, -2, 36, -2)
                            .addComponent(txtApellidoVendedor, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo3, -2, 36, -2)
                            .addComponent(txtTelefonoVendedor, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo4, -2, 36, -2)
                            .addComponent(txtCorreoVendedor, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo5, -2, 36, -2)
                            .addComponent(cmbSucursalVendedor, -2, 36, -2))
                    .addGap(10, 10, 10))
            .addGroup(
                pFormularioLayout
                    .createSequentialGroup()
                    .addComponent(btnNuevoVendedor, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnAgregarVendedor, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnEditarVendedor, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnCargarVendedores, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnEliminarVendedor, -2, 36, -2)));
    tblVendedores.setBackground(new java.awt.Color(255, 255, 255));
    tblVendedores.setForeground(new java.awt.Color(30, 41, 59));
    tblVendedores.setFont(new java.awt.Font("Segoe UI", 0, 14));
    tblVendedores.setRowHeight(30);
    tblVendedores.setSelectionBackground(new java.awt.Color(219, 234, 254));
    tblVendedores.setSelectionForeground(new java.awt.Color(30, 64, 175));
    tblVendedores.setGridColor(new java.awt.Color(226, 232, 240));
    tblVendedores.setShowVerticalLines(false);
    tblVendedores.setFillsViewportHeight(true);
    tblVendedores.setSelectionMode(0);
    tblVendedores.setModel(
        new javax.swing.table.DefaultTableModel(
            new Object[0][6],
            new String[] {"ID", "Nombre", "Apellido", "Teléfono", "Correo", "Sucursal"}) {
          public boolean isCellEditable(int row, int column) {
            return false;
          }
        });
    jScrollPane1.setViewportView(tblVendedores);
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

  private void txtCodigoVendedorActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtCodigoVendedorActionPerformed
  } // GEN-LAST:event_txtCodigoVendedorActionPerformed

  private void txtNombreVendedorActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtNombreVendedorActionPerformed
  } // GEN-LAST:event_txtNombreVendedorActionPerformed

  private void txtApellidoVendedorActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtApellidoVendedorActionPerformed
  } // GEN-LAST:event_txtApellidoVendedorActionPerformed

  private void txtTelefonoVendedorActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtTelefonoVendedorActionPerformed
  } // GEN-LAST:event_txtTelefonoVendedorActionPerformed

  private void txtCorreoVendedorActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtCorreoVendedorActionPerformed
  } // GEN-LAST:event_txtCorreoVendedorActionPerformed

  private void btnAgregarVendedorActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnAgregarVendedorActionPerformed
  } // GEN-LAST:event_btnAgregarVendedorActionPerformed

  private void btnCargarVendedoresActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnCargarVendedoresActionPerformed
  } // GEN-LAST:event_btnCargarVendedoresActionPerformed

  // Variables declaration - do not modify//GEN-BEGIN:variables
  public javax.swing.JLabel lblTitulo;
  public javax.swing.JPanel pFormulario;
  public javax.swing.JLabel lblCampo0;
  public javax.swing.JLabel lblCampo1;
  public javax.swing.JLabel lblCampo2;
  public javax.swing.JLabel lblCampo3;
  public javax.swing.JLabel lblCampo4;
  public javax.swing.JLabel lblCampo5;
  public javax.swing.JTextField txtCodigoVendedor;
  public javax.swing.JTextField txtNombreVendedor;
  public javax.swing.JTextField txtApellidoVendedor;
  public javax.swing.JTextField txtTelefonoVendedor;
  public javax.swing.JTextField txtCorreoVendedor;
  public javax.swing.JComboBox<String> cmbSucursalVendedor;
  public javax.swing.JButton btnNuevoVendedor;
  public javax.swing.JButton btnAgregarVendedor;
  public javax.swing.JButton btnEditarVendedor;
  public javax.swing.JButton btnCargarVendedores;
  public javax.swing.JButton btnEliminarVendedor;
  public javax.swing.JScrollPane jScrollPane1;
  public javax.swing.JTable tblVendedores;
  public javax.swing.JTextField txtBuscar;
  public javax.swing.JButton btnBuscar;
  public javax.swing.JButton btnLimpiarBusqueda;
  public javax.swing.JLabel lblResultados;
  // End of variables declaration//GEN-END:variables
}
