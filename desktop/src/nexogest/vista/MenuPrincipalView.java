package nexogest.vista;

/** Formulario editable desde Design de NetBeans. */
public class MenuPrincipalView extends javax.swing.JFrame {
  public MenuPrincipalView() {
    initComponents();
    setMinimumSize(new java.awt.Dimension(1000, 620));
    nexogest.tema.TemaVisual.aplicar(this);
    btnTema.addActionListener(e -> nexogest.tema.TemaVisual.alternar());
  }

  @SuppressWarnings("unchecked")
  // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
  private void initComponents() {
    pBarra = new javax.swing.JPanel();
    lblMarca = new javax.swing.JLabel();
    btnInicio = new javax.swing.JButton();
    btnTema = new javax.swing.JButton();
    btnSalir = new javax.swing.JButton();
    pEscritorio = new javax.swing.JPanel();
    this.setTitle("NexoGest · Menú principal");
    this.setDefaultCloseOperation(0);
    this.setBackground(new java.awt.Color(245, 247, 251));
    pBarra.setBackground(new java.awt.Color(245, 247, 251));
    lblMarca.setText("NexoGest  /  Administración");
    lblMarca.setForeground(new java.awt.Color(30, 41, 59));
    lblMarca.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblMarca.setHorizontalAlignment(2);
    btnInicio.setText("Inicio");
    btnInicio.setBackground(new java.awt.Color(67, 56, 202));
    btnInicio.setForeground(new java.awt.Color(255, 255, 255));
    btnInicio.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnInicio.setOpaque(true);
    btnInicio.setFocusPainted(false);
    btnInicio.setBorderPainted(false);
    btnTema.setText("Tema: Claro");
    btnTema.setBackground(new java.awt.Color(67, 56, 202));
    btnTema.setForeground(new java.awt.Color(255, 255, 255));
    btnTema.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnTema.setOpaque(true);
    btnTema.setFocusPainted(false);
    btnTema.setBorderPainted(false);
    btnSalir.setText("Salir del sistema");
    btnSalir.setBackground(new java.awt.Color(71, 85, 105));
    btnSalir.setForeground(new java.awt.Color(255, 255, 255));
    btnSalir.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnSalir.setOpaque(true);
    btnSalir.setFocusPainted(false);
    btnSalir.setBorderPainted(false);
    javax.swing.GroupLayout pBarraLayout = new javax.swing.GroupLayout(pBarra);
    pBarra.setLayout(pBarraLayout);
    pBarraLayout.setHorizontalGroup(
        pBarraLayout
            .createSequentialGroup()
            .addGap(24, 24, 24)
            .addComponent(lblMarca, 180, 250, 32767)
            .addGap(16, 16, 16)
            .addComponent(btnInicio, -2, 120, -2)
            .addGap(12, 12, 12)
            .addComponent(btnTema, -2, 150, -2)
            .addGap(12, 12, 12)
            .addComponent(btnSalir, -2, 160, -2)
            .addGap(24, 24, 24));
    pBarraLayout.setVerticalGroup(
        pBarraLayout
            .createSequentialGroup()
            .addGap(12, 12, 12)
            .addGroup(
                pBarraLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMarca, -2, 38, -2)
                    .addComponent(btnInicio, -2, 38, -2)
                    .addComponent(btnTema, -2, 38, -2)
                    .addComponent(btnSalir, -2, 38, -2))
            .addGap(12, 12, 12));
    pEscritorio.setBackground(new java.awt.Color(245, 247, 251));
    javax.swing.GroupLayout pEscritorioLayout = new javax.swing.GroupLayout(pEscritorio);
    pEscritorio.setLayout(pEscritorioLayout);
    pEscritorioLayout.setHorizontalGroup(
        pEscritorioLayout
            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1000, 32767));
    pEscritorioLayout.setVerticalGroup(
        pEscritorioLayout
            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 660, 32767));
    javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(formLayout);
    formLayout.setHorizontalGroup(
        formLayout
            .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pBarra, 750, 1100, 32767)
            .addComponent(pEscritorio, 750, 1100, 32767));
    formLayout.setVerticalGroup(
        formLayout
            .createSequentialGroup()
            .addComponent(pBarra, -2, 62, -2)
            .addComponent(pEscritorio, 0, 660, 32767));
    pack();
    setLocationRelativeTo(null);
  } // </editor-fold>//GEN-END:initComponents

  // Variables declaration - do not modify//GEN-BEGIN:variables
  public javax.swing.JPanel pBarra;
  public javax.swing.JLabel lblMarca;
  public javax.swing.JButton btnInicio;
  public javax.swing.JButton btnTema;
  public javax.swing.JButton btnSalir;
  public javax.swing.JPanel pEscritorio;
  // End of variables declaration//GEN-END:variables
}
