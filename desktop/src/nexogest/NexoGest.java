package nexogest;

import java.awt.EventQueue;
import nexogest.controlador.LoginViewController;
import nexogest.tema.TemaVisual;
import nexogest.vista.LoginView;

/** Punto de entrada de la aplicación de escritorio. */
public final class NexoGest {
  private NexoGest() {}

  public static void main(String[] args) {
    EventQueue.invokeLater(
        () -> {
          TemaVisual.iniciar();
          LoginView vista = new LoginView();
          new LoginViewController(vista);
          vista.setLocationRelativeTo(null);
          vista.setVisible(true);
        });
  }
}
