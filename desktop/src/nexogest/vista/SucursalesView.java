package nexogest.vista;

/** Formulario editable desde Design de NetBeans. */
public class SucursalesView extends javax.swing.JPanel {
  public SucursalesView() {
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
    txtCodigoSucursal = new javax.swing.JTextField();
    txtNombreSucursal = new javax.swing.JTextField();
    cmbDepartamentoSucursal = new javax.swing.JComboBox<>();
    cmbMunicipioSucursal = new javax.swing.JComboBox<>();
    txtDireccionSucursal = new javax.swing.JTextField();
    txtTelefonoSucursal = new javax.swing.JTextField();
    btnNuevoSucursal = new javax.swing.JButton();
    btnAgregarSucursal = new javax.swing.JButton();
    btnEditarSucursal = new javax.swing.JButton();
    btnCargarSucursales = new javax.swing.JButton();
    btnEliminarSucursal = new javax.swing.JButton();
    jScrollPane1 = new javax.swing.JScrollPane();
    tblSucursales = new javax.swing.JTable();
    this.setBackground(new java.awt.Color(245, 247, 251));
    lblTitulo.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/sucursales.png")));
    lblTitulo.setIconTextGap(12);
    lblTitulo.setText("GESTIÓN DE SUCURSALES");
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
    lblCampo2.setText("Departamento:");
    lblCampo2.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo2.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo2.setHorizontalAlignment(2);
    lblCampo3.setText("Municipio:");
    lblCampo3.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo3.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo3.setHorizontalAlignment(2);
    lblCampo4.setText("Dirección:");
    lblCampo4.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo4.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo4.setHorizontalAlignment(2);
    lblCampo5.setText("Teléfono:");
    lblCampo5.setForeground(new java.awt.Color(30, 41, 59));
    lblCampo5.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblCampo5.setHorizontalAlignment(2);
    txtCodigoSucursal.setBackground(new java.awt.Color(255, 255, 255));
    txtCodigoSucursal.setForeground(new java.awt.Color(30, 41, 59));
    txtCodigoSucursal.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtCodigoSucursal.addActionListener(this::txtCodigoSucursalActionPerformed);
    txtNombreSucursal.setBackground(new java.awt.Color(255, 255, 255));
    txtNombreSucursal.setForeground(new java.awt.Color(30, 41, 59));
    txtNombreSucursal.setFont(new java.awt.Font("Segoe UI", 0, 14));
    cmbDepartamentoSucursal.setBackground(new java.awt.Color(255, 255, 255));
    cmbDepartamentoSucursal.setForeground(new java.awt.Color(30, 41, 59));
    cmbDepartamentoSucursal.setFont(new java.awt.Font("Segoe UI", 0, 14));
    cmbDepartamentoSucursal.setEditable(false);
    cmbDepartamentoSucursal.setModel(
        new javax.swing.DefaultComboBoxModel<>(
            new String[] {
              "Alta Verapaz",
              "Baja Verapaz",
              "Chimaltenango",
              "Chiquimula",
              "El Progreso",
              "Escuintla",
              "Guatemala",
              "Huehuetenango",
              "Izabal",
              "Jalapa",
              "Jutiapa",
              "Petén",
              "Quetzaltenango",
              "Quiché",
              "Retalhuleu",
              "Sacatepéquez",
              "San Marcos",
              "Santa Rosa",
              "Sololá",
              "Suchitepéquez",
              "Totonicapán",
              "Zacapa"
            }));
    cmbMunicipioSucursal.setBackground(new java.awt.Color(255, 255, 255));
    cmbMunicipioSucursal.setForeground(new java.awt.Color(30, 41, 59));
    cmbMunicipioSucursal.setFont(new java.awt.Font("Segoe UI", 0, 14));
    cmbMunicipioSucursal.setEditable(false);
    cmbMunicipioSucursal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
    txtDireccionSucursal.setBackground(new java.awt.Color(255, 255, 255));
    txtDireccionSucursal.setForeground(new java.awt.Color(30, 41, 59));
    txtDireccionSucursal.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtTelefonoSucursal.setBackground(new java.awt.Color(255, 255, 255));
    txtTelefonoSucursal.setForeground(new java.awt.Color(30, 41, 59));
    txtTelefonoSucursal.setFont(new java.awt.Font("Segoe UI", 0, 14));
    txtTelefonoSucursal.addActionListener(this::txtTelefonoSucursalActionPerformed);
    btnNuevoSucursal.setText("Nuevo");
    btnNuevoSucursal.setBackground(new java.awt.Color(67, 56, 202));
    btnNuevoSucursal.setForeground(new java.awt.Color(255, 255, 255));
    btnNuevoSucursal.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnNuevoSucursal.setOpaque(true);
    btnNuevoSucursal.setFocusPainted(false);
    btnNuevoSucursal.setBorderPainted(false);
    btnAgregarSucursal.setText("Guardar sucursal");
    btnAgregarSucursal.setBackground(new java.awt.Color(15, 118, 110));
    btnAgregarSucursal.setForeground(new java.awt.Color(255, 255, 255));
    btnAgregarSucursal.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnAgregarSucursal.setOpaque(true);
    btnAgregarSucursal.setFocusPainted(false);
    btnAgregarSucursal.setBorderPainted(false);
    btnAgregarSucursal.addActionListener(this::btnAgregarSucursalActionPerformed);
    btnEditarSucursal.setText("Editar");
    btnEditarSucursal.setBackground(new java.awt.Color(67, 56, 202));
    btnEditarSucursal.setForeground(new java.awt.Color(255, 255, 255));
    btnEditarSucursal.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnEditarSucursal.setOpaque(true);
    btnEditarSucursal.setFocusPainted(false);
    btnEditarSucursal.setBorderPainted(false);
    btnCargarSucursales.setText("Cargar");
    btnCargarSucursales.setBackground(new java.awt.Color(67, 56, 202));
    btnCargarSucursales.setForeground(new java.awt.Color(255, 255, 255));
    btnCargarSucursales.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnCargarSucursales.setOpaque(true);
    btnCargarSucursales.setFocusPainted(false);
    btnCargarSucursales.setBorderPainted(false);
    btnEliminarSucursal.setText("Eliminar");
    btnEliminarSucursal.setBackground(new java.awt.Color(185, 28, 28));
    btnEliminarSucursal.setForeground(new java.awt.Color(255, 255, 255));
    btnEliminarSucursal.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnEliminarSucursal.setOpaque(true);
    btnEliminarSucursal.setFocusPainted(false);
    btnEliminarSucursal.setBorderPainted(false);
    btnEliminarSucursal.addActionListener(this::btnEliminarSucursalActionPerformed);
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
                    .addComponent(txtCodigoSucursal, 120, 450, 32767)
                    .addComponent(txtNombreSucursal, 120, 450, 32767)
                    .addComponent(cmbDepartamentoSucursal, 120, 450, 32767)
                    .addComponent(cmbMunicipioSucursal, 120, 450, 32767)
                    .addComponent(txtDireccionSucursal, 120, 450, 32767)
                    .addComponent(txtTelefonoSucursal, 120, 450, 32767))
            .addGap(24, 24, 24)
            .addGroup(
                pFormularioLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnNuevoSucursal, -2, 190, -2)
                    .addComponent(btnAgregarSucursal, -2, 190, -2)
                    .addComponent(btnEditarSucursal, -2, 190, -2)
                    .addComponent(btnCargarSucursales, -2, 190, -2)
                    .addComponent(btnEliminarSucursal, -2, 190, -2)));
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
                            .addComponent(txtCodigoSucursal, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo1, -2, 36, -2)
                            .addComponent(txtNombreSucursal, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo2, -2, 36, -2)
                            .addComponent(cmbDepartamentoSucursal, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo3, -2, 36, -2)
                            .addComponent(cmbMunicipioSucursal, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo4, -2, 36, -2)
                            .addComponent(txtDireccionSucursal, -2, 36, -2))
                    .addGap(10, 10, 10)
                    .addGroup(
                        pFormularioLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampo5, -2, 36, -2)
                            .addComponent(txtTelefonoSucursal, -2, 36, -2))
                    .addGap(10, 10, 10))
            .addGroup(
                pFormularioLayout
                    .createSequentialGroup()
                    .addComponent(btnNuevoSucursal, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnAgregarSucursal, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnEditarSucursal, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnCargarSucursales, -2, 36, -2)
                    .addGap(10, 10, 10)
                    .addComponent(btnEliminarSucursal, -2, 36, -2)));
    tblSucursales.setBackground(new java.awt.Color(255, 255, 255));
    tblSucursales.setForeground(new java.awt.Color(30, 41, 59));
    tblSucursales.setFont(new java.awt.Font("Segoe UI", 0, 14));
    tblSucursales.setRowHeight(30);
    tblSucursales.setSelectionBackground(new java.awt.Color(219, 234, 254));
    tblSucursales.setSelectionForeground(new java.awt.Color(30, 64, 175));
    tblSucursales.setGridColor(new java.awt.Color(226, 232, 240));
    tblSucursales.setShowVerticalLines(false);
    tblSucursales.setFillsViewportHeight(true);
    tblSucursales.setSelectionMode(0);
    tblSucursales.setModel(
        new javax.swing.table.DefaultTableModel(
            new Object[0][6],
            new String[] {"ID", "Nombre", "Departamento", "Municipio", "Dirección", "Teléfono"}) {
          public boolean isCellEditable(int row, int column) {
            return false;
          }
        });
    jScrollPane1.setViewportView(tblSucursales);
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

  private void txtCodigoSucursalActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtCodigoSucursalActionPerformed
  } // GEN-LAST:event_txtCodigoSucursalActionPerformed

  private void txtTelefonoSucursalActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_txtTelefonoSucursalActionPerformed
  } // GEN-LAST:event_txtTelefonoSucursalActionPerformed

  private void btnAgregarSucursalActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnAgregarSucursalActionPerformed
  } // GEN-LAST:event_btnAgregarSucursalActionPerformed

  private void btnEliminarSucursalActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnEliminarSucursalActionPerformed
  } // GEN-LAST:event_btnEliminarSucursalActionPerformed

  private void btnSalirSucursalActionPerformed(
      java.awt.event.ActionEvent evt) { // GEN-FIRST:event_btnSalirSucursalActionPerformed
  } // GEN-LAST:event_btnSalirSucursalActionPerformed

  // Variables declaration - do not modify//GEN-BEGIN:variables
  public javax.swing.JLabel lblTitulo;
  public javax.swing.JPanel pFormulario;
  public javax.swing.JLabel lblCampo0;
  public javax.swing.JLabel lblCampo1;
  public javax.swing.JLabel lblCampo2;
  public javax.swing.JLabel lblCampo3;
  public javax.swing.JLabel lblCampo4;
  public javax.swing.JLabel lblCampo5;
  public javax.swing.JTextField txtCodigoSucursal;
  public javax.swing.JTextField txtNombreSucursal;
  public javax.swing.JComboBox<String> cmbDepartamentoSucursal;
  public javax.swing.JComboBox<String> cmbMunicipioSucursal;
  public javax.swing.JTextField txtDireccionSucursal;
  public javax.swing.JTextField txtTelefonoSucursal;
  public javax.swing.JButton btnNuevoSucursal;
  public javax.swing.JButton btnAgregarSucursal;
  public javax.swing.JButton btnEditarSucursal;
  public javax.swing.JButton btnCargarSucursales;
  public javax.swing.JButton btnEliminarSucursal;
  public javax.swing.JScrollPane jScrollPane1;
  public javax.swing.JTable tblSucursales;
  public javax.swing.JTextField txtBuscar;
  public javax.swing.JButton btnBuscar;
  public javax.swing.JButton btnLimpiarBusqueda;
  public javax.swing.JLabel lblResultados;
  // End of variables declaration//GEN-END:variables
}
