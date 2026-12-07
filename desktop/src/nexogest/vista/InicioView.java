package nexogest.vista;

/** Formulario editable desde Design de NetBeans. */
public class InicioView extends javax.swing.JPanel {
  public InicioView() {
    initComponents();
    nexogest.tema.TemaVisual.aplicar(this);
  }

  @SuppressWarnings("unchecked")
  // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
  private void initComponents() {
    lblTitulo = new javax.swing.JLabel();
    pProductos = new javax.swing.JPanel();
    lblProductos = new javax.swing.JLabel();
    descProductos = new javax.swing.JLabel();
    btnProductos = new javax.swing.JButton();
    pClientes = new javax.swing.JPanel();
    lblClientes = new javax.swing.JLabel();
    descClientes = new javax.swing.JLabel();
    btnClientes = new javax.swing.JButton();
    pVendedores = new javax.swing.JPanel();
    lblVendedores = new javax.swing.JLabel();
    descVendedores = new javax.swing.JLabel();
    btnVendedores = new javax.swing.JButton();
    pSucursales = new javax.swing.JPanel();
    lblSucursales = new javax.swing.JLabel();
    descSucursales = new javax.swing.JLabel();
    btnSucursales = new javax.swing.JButton();
    pVentas = new javax.swing.JPanel();
    lblVentas = new javax.swing.JLabel();
    descVentas = new javax.swing.JLabel();
    btnVentas = new javax.swing.JButton();
    this.setBackground(new java.awt.Color(245, 247, 251));
    lblTitulo.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/inicio.png")));
    lblTitulo.setIconTextGap(12);
    lblTitulo.setText("Menú principal de Gestión");
    lblTitulo.setForeground(new java.awt.Color(30, 41, 59));
    lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblTitulo.setHorizontalAlignment(0);
    pProductos.setBackground(new java.awt.Color(255, 255, 255));
    lblProductos.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/productos.png")));
    lblProductos.setIconTextGap(12);
    lblProductos.setText("Productos");
    lblProductos.setForeground(new java.awt.Color(30, 41, 59));
    lblProductos.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblProductos.setHorizontalAlignment(0);
    descProductos.setText("Precios, existencias y catálogo");
    descProductos.setForeground(new java.awt.Color(30, 41, 59));
    descProductos.setFont(new java.awt.Font("Segoe UI", 0, 13));
    descProductos.setHorizontalAlignment(0);
    btnProductos.setText("Abrir productos");
    btnProductos.setBackground(new java.awt.Color(67, 56, 202));
    btnProductos.setForeground(new java.awt.Color(255, 255, 255));
    btnProductos.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnProductos.setOpaque(true);
    btnProductos.setFocusPainted(false);
    btnProductos.setBorderPainted(false);
    javax.swing.GroupLayout pProductosLayout = new javax.swing.GroupLayout(pProductos);
    pProductos.setLayout(pProductosLayout);
    pProductosLayout.setHorizontalGroup(
        pProductosLayout
            .createSequentialGroup()
            .addGap(24, 24, 24)
            .addGroup(
                pProductosLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblProductos, 0, 360, 32767)
                    .addComponent(descProductos, 0, 360, 32767)
                    .addComponent(btnProductos, 0, 360, 32767))
            .addGap(24, 24, 24));
    pProductosLayout.setVerticalGroup(
        pProductosLayout
            .createSequentialGroup()
            .addGap(16, 16, 16)
            .addComponent(lblProductos, -2, 40, -2)
            .addGap(6, 6, 6)
            .addComponent(descProductos, -2, 24, -2)
            .addGap(12, 12, 12)
            .addComponent(btnProductos, -2, 36, -2)
            .addGap(16, 16, 16));
    pClientes.setBackground(new java.awt.Color(255, 255, 255));
    lblClientes.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/clientes.png")));
    lblClientes.setIconTextGap(12);
    lblClientes.setText("Clientes");
    lblClientes.setForeground(new java.awt.Color(30, 41, 59));
    lblClientes.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblClientes.setHorizontalAlignment(0);
    descClientes.setText("Datos y contacto de clientes");
    descClientes.setForeground(new java.awt.Color(30, 41, 59));
    descClientes.setFont(new java.awt.Font("Segoe UI", 0, 13));
    descClientes.setHorizontalAlignment(0);
    btnClientes.setText("Abrir clientes");
    btnClientes.setBackground(new java.awt.Color(67, 56, 202));
    btnClientes.setForeground(new java.awt.Color(255, 255, 255));
    btnClientes.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnClientes.setOpaque(true);
    btnClientes.setFocusPainted(false);
    btnClientes.setBorderPainted(false);
    javax.swing.GroupLayout pClientesLayout = new javax.swing.GroupLayout(pClientes);
    pClientes.setLayout(pClientesLayout);
    pClientesLayout.setHorizontalGroup(
        pClientesLayout
            .createSequentialGroup()
            .addGap(24, 24, 24)
            .addGroup(
                pClientesLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblClientes, 0, 360, 32767)
                    .addComponent(descClientes, 0, 360, 32767)
                    .addComponent(btnClientes, 0, 360, 32767))
            .addGap(24, 24, 24));
    pClientesLayout.setVerticalGroup(
        pClientesLayout
            .createSequentialGroup()
            .addGap(16, 16, 16)
            .addComponent(lblClientes, -2, 40, -2)
            .addGap(6, 6, 6)
            .addComponent(descClientes, -2, 24, -2)
            .addGap(12, 12, 12)
            .addComponent(btnClientes, -2, 36, -2)
            .addGap(16, 16, 16));
    pVendedores.setBackground(new java.awt.Color(255, 255, 255));
    lblVendedores.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/vendedores.png")));
    lblVendedores.setIconTextGap(12);
    lblVendedores.setText("Vendedores");
    lblVendedores.setForeground(new java.awt.Color(30, 41, 59));
    lblVendedores.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblVendedores.setHorizontalAlignment(0);
    descVendedores.setText("Equipo y sucursal asignada");
    descVendedores.setForeground(new java.awt.Color(30, 41, 59));
    descVendedores.setFont(new java.awt.Font("Segoe UI", 0, 13));
    descVendedores.setHorizontalAlignment(0);
    btnVendedores.setText("Abrir vendedores");
    btnVendedores.setBackground(new java.awt.Color(67, 56, 202));
    btnVendedores.setForeground(new java.awt.Color(255, 255, 255));
    btnVendedores.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnVendedores.setOpaque(true);
    btnVendedores.setFocusPainted(false);
    btnVendedores.setBorderPainted(false);
    javax.swing.GroupLayout pVendedoresLayout = new javax.swing.GroupLayout(pVendedores);
    pVendedores.setLayout(pVendedoresLayout);
    pVendedoresLayout.setHorizontalGroup(
        pVendedoresLayout
            .createSequentialGroup()
            .addGap(24, 24, 24)
            .addGroup(
                pVendedoresLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblVendedores, 0, 360, 32767)
                    .addComponent(descVendedores, 0, 360, 32767)
                    .addComponent(btnVendedores, 0, 360, 32767))
            .addGap(24, 24, 24));
    pVendedoresLayout.setVerticalGroup(
        pVendedoresLayout
            .createSequentialGroup()
            .addGap(16, 16, 16)
            .addComponent(lblVendedores, -2, 40, -2)
            .addGap(6, 6, 6)
            .addComponent(descVendedores, -2, 24, -2)
            .addGap(12, 12, 12)
            .addComponent(btnVendedores, -2, 36, -2)
            .addGap(16, 16, 16));
    pSucursales.setBackground(new java.awt.Color(255, 255, 255));
    lblSucursales.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/sucursales.png")));
    lblSucursales.setIconTextGap(12);
    lblSucursales.setText("Sucursales");
    lblSucursales.setForeground(new java.awt.Color(30, 41, 59));
    lblSucursales.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblSucursales.setHorizontalAlignment(0);
    descSucursales.setText("Ubicaciones y teléfonos");
    descSucursales.setForeground(new java.awt.Color(30, 41, 59));
    descSucursales.setFont(new java.awt.Font("Segoe UI", 0, 13));
    descSucursales.setHorizontalAlignment(0);
    btnSucursales.setText("Abrir sucursales");
    btnSucursales.setBackground(new java.awt.Color(67, 56, 202));
    btnSucursales.setForeground(new java.awt.Color(255, 255, 255));
    btnSucursales.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnSucursales.setOpaque(true);
    btnSucursales.setFocusPainted(false);
    btnSucursales.setBorderPainted(false);
    javax.swing.GroupLayout pSucursalesLayout = new javax.swing.GroupLayout(pSucursales);
    pSucursales.setLayout(pSucursalesLayout);
    pSucursalesLayout.setHorizontalGroup(
        pSucursalesLayout
            .createSequentialGroup()
            .addGap(24, 24, 24)
            .addGroup(
                pSucursalesLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSucursales, 0, 360, 32767)
                    .addComponent(descSucursales, 0, 360, 32767)
                    .addComponent(btnSucursales, 0, 360, 32767))
            .addGap(24, 24, 24));
    pSucursalesLayout.setVerticalGroup(
        pSucursalesLayout
            .createSequentialGroup()
            .addGap(16, 16, 16)
            .addComponent(lblSucursales, -2, 40, -2)
            .addGap(6, 6, 6)
            .addComponent(descSucursales, -2, 24, -2)
            .addGap(12, 12, 12)
            .addComponent(btnSucursales, -2, 36, -2)
            .addGap(16, 16, 16));
    pVentas.setBackground(new java.awt.Color(255, 255, 255));
    lblVentas.setIcon(
        new javax.swing.ImageIcon(
            getClass().getResource("/nexogest/recursos/imagenes/ventas.png")));
    lblVentas.setIconTextGap(12);
    lblVentas.setText("Ventas");
    lblVentas.setForeground(new java.awt.Color(30, 41, 59));
    lblVentas.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblVentas.setHorizontalAlignment(2);
    descVentas.setText("Registra productos, cantidades y pagos. Consulta el historial.");
    descVentas.setForeground(new java.awt.Color(30, 41, 59));
    descVentas.setFont(new java.awt.Font("Segoe UI", 0, 13));
    descVentas.setHorizontalAlignment(2);
    btnVentas.setText("Abrir ventas");
    btnVentas.setBackground(new java.awt.Color(67, 56, 202));
    btnVentas.setForeground(new java.awt.Color(255, 255, 255));
    btnVentas.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnVentas.setOpaque(true);
    btnVentas.setFocusPainted(false);
    btnVentas.setBorderPainted(false);
    javax.swing.GroupLayout pVentasLayout = new javax.swing.GroupLayout(pVentas);
    pVentas.setLayout(pVentasLayout);
    pVentasLayout.setHorizontalGroup(
        pVentasLayout
            .createSequentialGroup()
            .addGap(24, 24, 24)
            .addGroup(
                pVentasLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblVentas, 0, 600, 32767)
                    .addComponent(descVentas, 0, 600, 32767))
            .addGap(24, 24, 24)
            .addComponent(btnVentas, -2, 210, -2)
            .addGap(24, 24, 24));
    pVentasLayout.setVerticalGroup(
        pVentasLayout
            .createSequentialGroup()
            .addGap(16, 16, 16)
            .addGroup(
                pVentasLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(
                        pVentasLayout
                            .createSequentialGroup()
                            .addComponent(lblVentas, -2, 40, -2)
                            .addGap(6, 6, 6)
                            .addComponent(descVentas, -2, 24, -2))
                    .addGroup(
                        pVentasLayout
                            .createSequentialGroup()
                            .addGap(17, 17, 17)
                            .addComponent(btnVentas, -2, 36, -2)))
            .addGap(16, 16, 16));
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
                            .addComponent(pProductos, 220, 460, 32767)
                            .addGap(20, 20, 20)
                            .addComponent(pClientes, 220, 460, 32767))
                    .addGroup(
                        formLayout
                            .createSequentialGroup()
                            .addComponent(pVendedores, 220, 460, 32767)
                            .addGap(20, 20, 20)
                            .addComponent(pSucursales, 220, 460, 32767))
                    .addComponent(pVentas, 0, 1000, 32767))
            .addGap(24, 24, 24));
    formLayout.setVerticalGroup(
        formLayout
            .createSequentialGroup()
            .addGap(20, 20, 20)
            .addComponent(lblTitulo, -2, 44, -2)
            .addGap(20, 20, 20)
            .addGroup(
                formLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pProductos, -2, -1, -2)
                    .addComponent(pClientes, -2, -1, -2))
            .addGap(16, 16, 16)
            .addGroup(
                formLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pVendedores, -2, -1, -2)
                    .addComponent(pSucursales, -2, -1, -2))
            .addGap(16, 16, 16)
            .addComponent(pVentas, -2, -1, -2)
            .addGap(0, 0, 32767)
            .addGap(28, 28, 28));
  } // </editor-fold>//GEN-END:initComponents

  // Variables declaration - do not modify//GEN-BEGIN:variables
  public javax.swing.JLabel lblTitulo;
  public javax.swing.JPanel pProductos;
  public javax.swing.JLabel lblProductos;
  public javax.swing.JLabel descProductos;
  public javax.swing.JButton btnProductos;
  public javax.swing.JPanel pClientes;
  public javax.swing.JLabel lblClientes;
  public javax.swing.JLabel descClientes;
  public javax.swing.JButton btnClientes;
  public javax.swing.JPanel pVendedores;
  public javax.swing.JLabel lblVendedores;
  public javax.swing.JLabel descVendedores;
  public javax.swing.JButton btnVendedores;
  public javax.swing.JPanel pSucursales;
  public javax.swing.JLabel lblSucursales;
  public javax.swing.JLabel descSucursales;
  public javax.swing.JButton btnSucursales;
  public javax.swing.JPanel pVentas;
  public javax.swing.JLabel lblVentas;
  public javax.swing.JLabel descVentas;
  public javax.swing.JButton btnVentas;
  // End of variables declaration//GEN-END:variables
}
