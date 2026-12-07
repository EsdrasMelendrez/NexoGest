package nexogest.vista;

/** Formulario editable desde Design de NetBeans. */
public class LoginView extends javax.swing.JFrame {
  public LoginView() {
    initComponents();
    nexogest.tema.TemaVisual.aplicar(this);
    btnTema.addActionListener(e -> nexogest.tema.TemaVisual.alternar());
    final char oculto = txtClave.getEchoChar();
    btnMostrarClave.addActionListener(
        e -> {
          txtClave.setEchoChar(btnMostrarClave.isSelected() ? (char) 0 : oculto);
          btnMostrarClave.setText(
              btnMostrarClave.isSelected() ? "Ocultar contraseña" : "Mostrar contraseña");
        });
    getRootPane().setDefaultButton(btnLogin);
  }

  @SuppressWarnings("unchecked")
  // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
  private void initComponents() {
    btnTema = new javax.swing.JButton("Tema: Claro");
    btnTema.setFont(new java.awt.Font("Segoe UI", 0, 13));
    btnTema.setBackground(new java.awt.Color(241, 245, 249));
    btnTema.setForeground(new java.awt.Color(67, 56, 202));
    btnTema.setFocusPainted(false);
    btnMostrarClave = new javax.swing.JToggleButton();
    btnMostrarClave.setText("Mostrar contraseña");
    btnMostrarClave.setFocusPainted(false);
    btnMostrarClave.setBackground(new java.awt.Color(241, 245, 249));
    btnMostrarClave.setForeground(new java.awt.Color(67, 56, 202));
    btnMostrarClave.setFont(new java.awt.Font("Segoe UI", 0, 13));
    pAcceso = new javax.swing.JPanel();
    lblTitulo = new javax.swing.JLabel();
    lblSubtitulo = new javax.swing.JLabel();
    lblEmail = new javax.swing.JLabel();
    txtEmail = new javax.swing.JTextField();
    lblClave = new javax.swing.JLabel();
    txtClave = new javax.swing.JPasswordField();
    btnLogin = new javax.swing.JButton();
    this.setBackground(new java.awt.Color(245, 247, 251));
    this.setTitle("NexoGest · Iniciar sesión");
    this.setDefaultCloseOperation(3);
    pAcceso.setBackground(new java.awt.Color(255, 255, 255));
    lblTitulo.setIcon(
        new javax.swing.ImageIcon(getClass().getResource("/nexogest/recursos/imagenes/login.png")));
    lblTitulo.setIconTextGap(12);
    lblTitulo.setText("Bienvenido");
    lblTitulo.setForeground(new java.awt.Color(30, 41, 59));
    lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22));
    lblTitulo.setHorizontalAlignment(0);
    lblSubtitulo.setText("Ingresa tus credenciales para continuar");
    lblSubtitulo.setForeground(new java.awt.Color(30, 41, 59));
    lblSubtitulo.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblSubtitulo.setHorizontalAlignment(0);
    lblEmail.setText("Usuario");
    lblEmail.setForeground(new java.awt.Color(30, 41, 59));
    lblEmail.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblEmail.setHorizontalAlignment(2);
    txtEmail.setBackground(new java.awt.Color(255, 255, 255));
    txtEmail.setForeground(new java.awt.Color(30, 41, 59));
    txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 14));
    lblClave.setText("Contraseña");
    lblClave.setForeground(new java.awt.Color(30, 41, 59));
    lblClave.setFont(new java.awt.Font("Segoe UI", 1, 13));
    lblClave.setHorizontalAlignment(2);
    txtClave.setBackground(new java.awt.Color(255, 255, 255));
    txtClave.setForeground(new java.awt.Color(30, 41, 59));
    txtClave.setFont(new java.awt.Font("Segoe UI", 0, 14));
    btnLogin.setText("Iniciar sesión");
    btnLogin.setBackground(new java.awt.Color(67, 56, 202));
    btnLogin.setForeground(new java.awt.Color(255, 255, 255));
    btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 13));
    btnLogin.setOpaque(true);
    btnLogin.setFocusPainted(false);
    btnLogin.setBorderPainted(false);
    javax.swing.GroupLayout pAccesoLayout = new javax.swing.GroupLayout(pAcceso);
    pAcceso.setLayout(pAccesoLayout);
    pAccesoLayout.setHorizontalGroup(
        pAccesoLayout
            .createSequentialGroup()
            .addGap(24, 24, 24)
            .addGroup(
                pAccesoLayout
                    .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, 200, 330, 32767)
                    .addComponent(lblSubtitulo, 200, 330, 32767)
                    .addComponent(lblEmail, 200, 330, 32767)
                    .addComponent(txtEmail, 200, 330, 32767)
                    .addComponent(lblClave, 200, 330, 32767)
                    .addComponent(txtClave, 200, 330, 32767)
                    .addComponent(btnMostrarClave, 200, 330, 32767)
                    .addComponent(btnLogin, 200, 330, 32767)
                    .addComponent(btnTema, 200, 330, 32767))
            .addGap(24, 24, 24));
    pAccesoLayout.setVerticalGroup(
        pAccesoLayout
            .createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(
                pAccesoLayout
                    .createSequentialGroup()
                    .addComponent(lblTitulo, -2, 44, -2)
                    .addGap(4, 4, 4)
                    .addComponent(lblSubtitulo, -2, 26, -2)
                    .addGap(20, 20, 20)
                    .addComponent(lblEmail, -2, 22, -2)
                    .addGap(6, 6, 6)
                    .addComponent(txtEmail, -2, 38, -2)
                    .addGap(16, 16, 16)
                    .addComponent(lblClave, -2, 22, -2)
                    .addGap(6, 6, 6)
                    .addComponent(txtClave, -2, 38, -2)
                    .addGap(8, 8, 8)
                    .addComponent(btnMostrarClave, -2, 30, -2)
                    .addGap(22, 22, 22)
                    .addComponent(btnLogin, -2, 38, -2)
                    .addGap(12, 12, 12)
                    .addComponent(btnTema, -2, 32, -2))
            .addGap(20, 20, 20));
    javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(formLayout);
    formLayout.setHorizontalGroup(
        formLayout
            .createSequentialGroup()
            .addGap(0, 60, 32767)
            .addComponent(pAcceso, -2, 380, -2)
            .addGap(0, 60, 32767));
    formLayout.setVerticalGroup(
        formLayout
            .createSequentialGroup()
            .addGap(0, 45, 32767)
            .addComponent(pAcceso, -2, -1, -2)
            .addGap(0, 45, 32767));
    pack();
    setLocationRelativeTo(null);
  } // </editor-fold>//GEN-END:initComponents

  // Variables declaration - do not modify//GEN-BEGIN:variables
  public javax.swing.JButton btnTema;
  public javax.swing.JPanel pAcceso;
  public javax.swing.JLabel lblTitulo;
  public javax.swing.JLabel lblSubtitulo;
  public javax.swing.JLabel lblEmail;
  public javax.swing.JTextField txtEmail;
  public javax.swing.JLabel lblClave;
  public javax.swing.JPasswordField txtClave;
  public javax.swing.JButton btnLogin;
  public javax.swing.JToggleButton btnMostrarClave;
  // End of variables declaration//GEN-END:variables
}
