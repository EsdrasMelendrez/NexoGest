package nexogest.vista;

/** Formulario editable desde Design de NetBeans. */
public class HistorialVentasView extends javax.swing.JPanel {
  public HistorialVentasView() {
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
    lblIndicacion = new javax.swing.JLabel();
    scrollVentas = new javax.swing.JScrollPane();
    tblVentas = new javax.swing.JTable();
    btnAbrir = new javax.swing.JButton();
    btnCerrar = new javax.swing.JButton();
    this.setBackground(new java.awt.Color(245, 247, 251));
    lblTitulo.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/ventas.png")));
    lblTitulo.setIconTextGap(12);
    lblTitulo.setText("HISTORIAL DE VENTAS");
    lblTitulo.setForeground(new java.awt.Color(30, 41, 59));
    lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblTitulo.setHorizontalAlignment(0);
    lblIndicacion.setText("Seleccione una venta y pulse Abrir seleccionada.");
    lblIndicacion.setForeground(new java.awt.Color(30, 41, 59));
    lblIndicacion.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblIndicacion.setHorizontalAlignment(2);
    tblVentas.setBackground(new java.awt.Color(255, 255, 255));
    tblVentas.setForeground(new java.awt.Color(30, 41, 59));
    tblVentas.setFont(new java.awt.Font("Segoe UI", 0, 14));
    tblVentas.setRowHeight(30);
    tblVentas.setSelectionBackground(new java.awt.Color(219, 234, 254));
    tblVentas.setSelectionForeground(new java.awt.Color(30, 64, 175));
    tblVentas.setGridColor(new java.awt.Color(226, 232, 240));
    tblVentas.setShowVerticalLines(false);
    tblVentas.setFillsViewportHeight(true);
    tblVentas.setSelectionMode(0);
    tblVentas.setModel(
        new javax.swing.table.DefaultTableModel(
            new Object[0][8],
            new String[] {
              "No.", "Fecha", "Cliente", "Vendedor", "Sucursal", "Pago", "Estado", "Total"
            }) {
          public boolean isCellEditable(int row, int column) {
            return false;
          }
        });
    scrollVentas.setViewportView(tblVentas);
    btnAbrir.setText("Abrir seleccionada");
    btnAbrir.setBackground(new java.awt.Color(67, 56, 202));
    btnAbrir.setForeground(new java.awt.Color(255, 255, 255));
    btnAbrir.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnAbrir.setOpaque(true);
    btnAbrir.setFocusPainted(false);
    btnAbrir.setBorderPainted(false);
    btnCerrar.setText("Cerrar");
    btnCerrar.setBackground(new java.awt.Color(71, 85, 105));
    btnCerrar.setForeground(new java.awt.Color(255, 255, 255));
    btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnCerrar.setOpaque(true);
    btnCerrar.setFocusPainted(false);
    btnCerrar.setBorderPainted(false);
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
                    .addComponent(lblIndicacion, 0, 1000, 32767)
                    .addGroup(
                        formLayout
                            .createSequentialGroup()
                            .addComponent(txtBuscar, 100, 400, 32767)
                            .addGap(12, 12, 12)
                            .addComponent(btnBuscar, -2, 110, -2)
                            .addGap(10, 10, 10)
                            .addComponent(btnLimpiarBusqueda, -2, 160, -2))
                    .addComponent(lblResultados, 0, -1, 32767)
                    .addComponent(scrollVentas, 0, 1000, 32767)
                    .addGroup(
                        formLayout
                            .createSequentialGroup()
                            .addGap(0, 0, 32767)
                            .addComponent(btnAbrir, -2, 190, -2)
                            .addGap(12, 12, 12)
                            .addComponent(btnCerrar, -2, 190, -2)))
            .addGap(24, 24, 24));
    formLayout.setVerticalGroup(
        formLayout
            .createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(
                formLayout
                    .createSequentialGroup()
                    .addComponent(lblTitulo, -2, 44, -2)
                    .addGap(10, 10, 10)
                    .addComponent(lblIndicacion, -2, 26, -2)
                    .addGap(12, 12, 12)
                    .addGroup(
                        formLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtBuscar, -2, 36, -2)
                            .addComponent(btnBuscar, -2, 36, -2)
                            .addComponent(btnLimpiarBusqueda, -2, 36, -2))
                    .addGap(6, 6, 6)
                    .addComponent(lblResultados, -2, 22, -2)
                    .addGap(10, 10, 10)
                    .addComponent(scrollVentas, 100, 320, 32767)
                    .addGap(16, 16, 16)
                    .addGroup(
                        formLayout
                            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAbrir, -2, 36, -2)
                            .addComponent(btnCerrar, -2, 36, -2)))
            .addGap(20, 20, 20));
  } // </editor-fold>//GEN-END:initComponents

  // Variables declaration - do not modify//GEN-BEGIN:variables
  public javax.swing.JLabel lblTitulo;
  public javax.swing.JLabel lblIndicacion;
  public javax.swing.JScrollPane scrollVentas;
  public javax.swing.JTable tblVentas;
  public javax.swing.JButton btnAbrir;
  public javax.swing.JButton btnCerrar;
  public javax.swing.JTextField txtBuscar;
  public javax.swing.JButton btnBuscar;
  public javax.swing.JButton btnLimpiarBusqueda;
  public javax.swing.JLabel lblResultados;
  // End of variables declaration//GEN-END:variables
}
