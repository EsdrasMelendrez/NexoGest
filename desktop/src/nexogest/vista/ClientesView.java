package nexogest.vista;

/** Formulario editable desde Design de NetBeans. */
public class ClientesView extends javax.swing.JPanel {
  public ClientesView() {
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
    txtCodigoCliente = new javax.swing.JTextField();
    txtNombreCliente = new javax.swing.JTextField();
    txtNitCliente = new javax.swing.JTextField();
    txtTelefonoCliente = new javax.swing.JTextField();
    txtCorreoCliente = new javax.swing.JTextField();
    btnNuevoCliente = new javax.swing.JButton();
    btnAgregarCliente = new javax.swing.JButton();
    btnEditarCliente = new javax.swing.JButton();
    btnCargarClientes = new javax.swing.JButton();
    btnEliminarCliente = new javax.swing.JButton();
    jScrollPane1 = new javax.swing.JScrollPane();
    tblClientes = new javax.swing.JTable();
    this.setBackground(new java.awt.Color(245, 247, 251));
    lblTitulo.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/clientes.png")));
    lblTitulo.setIconTextGap(12);
    lblTitulo.setText("GESTIÓN DE CLIENTES");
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
    lblCampo2.setText("NIT:");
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
    txtCodigoCliente.setBackground(new java.awt.Color(255, 255, 255));
    txtCodigoCliente.setForeground(new java.awt.Color(30, 41, 59));
    txtCodigoCliente.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtCodigoCliente.addActionListener(this::txtCodigoClienteActionPerformed);
    txtNombreCliente.setBackground(new java.awt.Color(255, 255, 255));
    txtNombreCliente.setForeground(new java.awt.Color(30, 41, 59));
    txtNombreCliente.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtNitCliente.setBackground(new java.awt.Color(255, 255, 255));
    txtNitCliente.setForeground(new java.awt.Color(30, 41, 59));
    txtNitCliente.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtNitCliente.addActionListener(this::txtNitClienteActionPerformed);
    txtTelefonoCliente.setBackground(new java.awt.Color(255, 255, 255));
    txtTelefonoCliente.setForeground(new java.awt.Color(30, 41, 59));
    txtTelefonoCliente.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtTelefonoCliente.addActionListener(this::txtTelefonoClienteActionPerformed);
    txtCorreoCliente.setBackground(new java.awt.Color(255, 255, 255));
    txtCorreoCliente.setForeground(new java.awt.Color(30, 41, 59));
    txtCorreoCliente.setFont(new java.awt.Font("Segoe UI", 0, 14));
    btnNuevoCliente.setText("Nuevo");
    btnNuevoCliente.setBackground(new java.awt.Color(67, 56, 202));
    btnNuevoCliente.setForeground(new java.awt.Color(255, 255, 255));
    btnNuevoCliente.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnNuevoCliente.setOpaque(true);
    btnNuevoCliente.setFocusPainted(false);
    btnNuevoCliente.setBorderPainted(false);
    btnAgregarCliente.setText("Guardar cliente");
    btnAgregarCliente.setBackground(new java.awt.Color(15, 118, 110));
    btnAgregarCliente.setForeground(new java.awt.Color(255, 255, 255));
    btnAgregarCliente.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnAgregarCliente.setOpaque(true);
    btnAgregarCliente.setFocusPainted(false);
    btnAgregarCliente.setBorderPainted(false);
    btnAgregarCliente.addActionListener(this::btnAgregarClienteActionPerformed);
    btnEditarCliente.setText("Editar");
    btnEditarCliente.setBackground(new java.awt.Color(67, 56, 202));
    btnEditarCliente.setForeground(new java.awt.Color(255, 255, 255));
    btnEditarCliente.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnEditarCliente.setOpaque(true);
    btnEditarCliente.setFocusPainted(false);
    btnEditarCliente.setBorderPainted(false);
    btnEditarCliente.addActionListener(this::btnEditarClienteActionPerformed);
    btnCargarClientes.setText("Cargar");
    btnCargarClientes.setBackground(new java.awt.Color(67, 56, 202));
    btnCargarClientes.setForeground(new java.awt.Color(255, 255, 255));
    btnCargarClientes.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnCargarClientes.setOpaque(true);
    btnCargarClientes.setFocusPainted(false);
    btnCargarClientes.setBorderPainted(false);
    btnCargarClientes.addActionListener(this::btnCargarClientesActionPerformed);
    btnEliminarCliente.setText("Eliminar");
    btnEliminarCliente.setBackground(new java.awt.Color(185, 28, 28));
    btnEliminarCliente.setForeground(new java.awt.Color(255, 255, 255));
    btnEliminarCliente.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnEliminarCliente.setOpaque(true);
    btnEliminarCliente.setFocusPainted(false);
    btnEliminarCliente.setBorderPainted(false);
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
                    .addComponent(lblCampo4, -2, -1, -2))
            .addGap(16, 16, 16)
            .addGroup(
                pFormularioLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtCodigoCliente, 120, 450, 32767)
                    .addComponent(txtNombreCliente, 120, 450, 32767)
                    .addComponent(txtNitCliente, 120, 450, 32767)
                    .addComponent(txtTelefonoCliente, 120, 450, 32767)
                    .addComponent(txtCorreoCliente, 120, 450, 32767))
            .addGap(24, 24, 24)
            .addGroup(
                pFormularioLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnNuevoCliente, -2, 190, -2)
                    .addComponent(btnAgregarCliente, -2, 190, -2)
                    .addComponent(btnEditarCliente, -2, 190, -2)
                    .addComponent(btnCargarClientes, -2, 190, -2)
                    .addComponent(btnEliminarCliente, -2, 190, -2)));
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
                            .addComponent(txtCodigoCliente, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo1, -2, 36, -2)
                            .addComponent(txtNombreCliente, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo2, -2, 36, -2)
                            .addComponent(txtNitCliente, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo3, -2, 36, -2)
                            .addComponent(txtTelefonoCliente, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo4, -2, 36, -2)
                            .addComponent(txtCorreoCliente, -2, 36, -2))
                    .addGap(10, 10, 10))
            .addGroup(
                pFormularioLayout
                    .createSequentialGroup()
                    .addComponent(btnNuevoCliente, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnAgregarCliente, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnEditarCliente, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnCargarClientes, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnEliminarCliente, -2, 36, -2)));
    tblClientes.setBackground(new java.awt.Color(255, 255, 255));
    tblClientes.setForeground(new java.awt.Color(30, 41, 59));
    tblClientes.setFont(new java.awt.Font("Segoe UI", 0, 14));
    tblClientes.setRowHeight(30);
    tblClientes.setSelectionBackground(new java.awt.Color(219, 234, 254));
    tblClientes.setSelectionForeground(new java.awt.Color(30, 64, 175));
    tblClientes.setGridColor(new java.awt.Color(226, 232, 240));
    tblClientes.setShowVerticalLines(false);
    tblClientes.setFillsViewportHeight(true);
    tblClientes.setSelectionMode(0);
    tblClientes.setModel(
        new javax.swing.table.DefaultTableModel(
            new Object[0][5], new String[] {"ID", "Nombre", "NIT", "Teléfono", "Correo"}) {
          public boolean isCellEditable(int row, int column) {
            return false;
          }
        });
    jScrollPane1.setViewportView(tblClientes);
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

  private void txtCodigoClienteActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtCodigoClienteActionPerformed
  } // GEN-LAST:event_txtCodigoClienteActionPerformed

  private void txtNitClienteActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtNitClienteActionPerformed
  } // GEN-LAST:event_txtNitClienteActionPerformed

  private void txtTelefonoClienteActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtTelefonoClienteActionPerformed
  } // GEN-LAST:event_txtTelefonoClienteActionPerformed

  private void btnAgregarClienteActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnAgregarClienteActionPerformed
  } // GEN-LAST:event_btnAgregarClienteActionPerformed

  private void btnEditarClienteActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnEditarClienteActionPerformed
  } // GEN-LAST:event_btnEditarClienteActionPerformed

  private void btnCargarClientesActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnCargarClientesActionPerformed
  } // GEN-LAST:event_btnCargarClientesActionPerformed

  private void btnSalirClienteActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnSalirClienteActionPerformed
  } // GEN-LAST:event_btnSalirClienteActionPerformed

  // Variables declaration - do not modify//GEN-BEGIN:variables
  public javax.swing.JLabel lblTitulo;
  public javax.swing.JPanel pFormulario;
  public javax.swing.JLabel lblCampo0;
  public javax.swing.JLabel lblCampo1;
  public javax.swing.JLabel lblCampo2;
  public javax.swing.JLabel lblCampo3;
  public javax.swing.JLabel lblCampo4;
  public javax.swing.JTextField txtCodigoCliente;
  public javax.swing.JTextField txtNombreCliente;
  public javax.swing.JTextField txtNitCliente;
  public javax.swing.JTextField txtTelefonoCliente;
  public javax.swing.JTextField txtCorreoCliente;
  public javax.swing.JButton btnNuevoCliente;
  public javax.swing.JButton btnAgregarCliente;
  public javax.swing.JButton btnEditarCliente;
  public javax.swing.JButton btnCargarClientes;
  public javax.swing.JButton btnEliminarCliente;
  public javax.swing.JScrollPane jScrollPane1;
  public javax.swing.JTable tblClientes;
  public javax.swing.JTextField txtBuscar;
  public javax.swing.JButton btnBuscar;
  public javax.swing.JButton btnLimpiarBusqueda;
  public javax.swing.JLabel lblResultados;
  // End of variables declaration//GEN-END:variables
}
