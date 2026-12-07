package nexogest.controlador;

import javax.swing.*;
import nexogest.servicios.ApiClient;
import nexogest.vista.*;
import org.json.JSONObject;

public class LoginViewController {
  private final LoginView vista;
  private boolean ocupado;

  public LoginViewController(LoginView vista) {
    this.vista = vista;
    vista.btnLogin.addActionListener(e -> validarLogin());
  }

  public void validarLogin() {
    if (ocupado) return;
    String usuario = vista.txtEmail.getText().trim();
    String clave = new String(vista.txtClave.getPassword());
    if (usuario.isEmpty() || clave.isEmpty()) {
      JOptionPane.showMessageDialog(vista, "Escribe tu usuario y contraseña.");
      return;
    }
    JSONObject datos = new JSONObject().put("usuario", usuario).put("clave", clave);
    final String url = ApiClient.url("login");
    ocupado = true;
    vista.btnLogin.setEnabled(false);
    vista.btnLogin.setText("Ingresando…");
    vista.txtEmail.setEditable(false);
    vista.txtClave.setEditable(false);
    new SwingWorker<JSONObject, Void>() {
      @Override
      protected JSONObject doInBackground() throws Exception {
        return new JSONObject(ApiClient.post(url, datos.toString()));
      }

      @Override
      protected void done() {
        try {
          JSONObject r = get();
          if (!r.optBoolean("ok"))
            throw new IllegalArgumentException(r.optString("mensaje", "Respuesta no válida"));
          ApiClient.usuarioActual = r.getJSONObject("data").getInt("id_usuario");
          MenuPrincipalView menu = new MenuPrincipalView();
          new MenuPrincipalController(menu);
          menu.setLocationRelativeTo(null);
          menu.setExtendedState(JFrame.MAXIMIZED_BOTH);
          menu.setVisible(true);
          vista.txtClave.setText("");
          vista.dispose();
        } catch (Exception e) {
          Throwable causa = e.getCause() == null ? e : e.getCause();
          String detalle = causa.getMessage();
          if (detalle == null || detalle.isBlank()) detalle = causa.getClass().getSimpleName();
          JOptionPane.showMessageDialog(
              vista,
              detalle
                  + "\nConexión: "
                  + url
                  + "\nVerifica mayúsculas y usa Mostrar contraseña para revisar lo escrito.",
              "No se pudo iniciar sesión",
              JOptionPane.ERROR_MESSAGE);
        } finally {
          ocupado = false;
          vista.btnLogin.setEnabled(true);
          vista.btnLogin.setText("Iniciar sesión");
          vista.txtEmail.setEditable(true);
          vista.txtClave.setEditable(true);
        }
      }
    }.execute();
  }
}
