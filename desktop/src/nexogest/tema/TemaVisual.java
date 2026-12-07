package nexogest.tema;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.*;
import java.util.Objects;
import java.util.prefs.Preferences;
import javax.swing.*;
import javax.swing.text.JTextComponent;

/** Paleta compartida. Los formularios conservan su diseño en los archivos .form. */
public final class TemaVisual {
  private static final Preferences PREFERENCIAS = Preferences.userRoot().node("nexogest/tema");
  private static final String COLOR_ORIGINAL = "nexogest.colorOriginal";
  private static boolean oscuro = PREFERENCIAS.getBoolean("temaOscuro", false);
  private static final Image ICONO =
      new ImageIcon(
              Objects.requireNonNull(
                  TemaVisual.class.getResource("/nexogest/recursos/imagenes/nexogest.png"),
                  "No se encontró el logo de NexoGest"))
          .getImage();

  private TemaVisual() {}

  private static Color fondo() {
    return oscuro ? new Color(15, 23, 42) : new Color(245, 247, 251);
  }

  private static Color superficie() {
    return oscuro ? new Color(30, 41, 59) : Color.WHITE;
  }

  private static Color texto() {
    return oscuro ? new Color(226, 232, 240) : new Color(30, 41, 59);
  }

  private static Color linea() {
    return oscuro ? new Color(71, 85, 105) : new Color(203, 213, 225);
  }

  private static Color seleccion() {
    return oscuro ? new Color(67, 56, 202) : new Color(224, 231, 255);
  }

  private static Color deshabilitado() {
    return oscuro ? new Color(148, 163, 184) : new Color(100, 116, 139);
  }

  public static void iniciar() {
    instalarTema();
  }

  private static void instalarTema() {
    try {
      UIManager.setLookAndFeel(oscuro ? new FlatDarkLaf() : new FlatLightLaf());
    } catch (UnsupportedLookAndFeelException e) {
      throw new IllegalStateException("No se pudo iniciar el tema de NexoGest", e);
    }
    configurarColores();
  }

  private static void configurarColores() {
    for (String clave :
        new String[] {
          "Panel.background",
          "OptionPane.background",
          "control",
          "Menu.background",
          "MenuItem.background"
        }) {
      UIManager.put(clave, fondo());
    }
    for (String clave :
        new String[] {
          "Label.foreground",
          "OptionPane.messageForeground",
          "textText",
          "ComboBox.foreground",
          "List.foreground",
          "MenuItem.foreground",
          "FormattedTextField.foreground",
          "Spinner.foreground"
        }) {
      UIManager.put(clave, texto());
    }
    for (String clave :
        new String[] {
          "ComboBox.background",
          "TextField.background",
          "TextArea.background",
          "List.background",
          "Table.background",
          "Spinner.background",
          "Spinner.buttonBackground",
          "FormattedTextField.background",
          "FormattedTextField.inactiveBackground",
          "FormattedTextField.disabledBackground",
          "Button.disabledBackground",
          "ToggleButton.disabledBackground",
          "ScrollBar.background",
          "ScrollBar.track"
        }) {
      UIManager.put(clave, superficie());
    }
    for (String clave : new String[] {"List.selectionBackground", "ComboBox.selectionBackground"})
      UIManager.put(clave, seleccion());
    for (String clave :
        new String[] {
          "List.selectionForeground",
          "ComboBox.selectionForeground",
          "Spinner.buttonArrowColor",
          "Spinner.buttonHoverArrowColor",
          "Spinner.buttonPressedArrowColor"
        }) UIManager.put(clave, texto());
    for (String clave :
        new String[] {
          "Button.disabledText", "ToggleButton.disabledText", "Label.disabledForeground"
        }) UIManager.put(clave, deshabilitado());
    UIManager.put("Spinner.buttonSeparatorColor", linea());
    UIManager.put("ScrollBar.thumb", linea());
    UIManager.put("ToolTip.background", superficie());
    UIManager.put("ToolTip.foreground", texto());
    UIManager.put("TableHeader.background", superficie());
    UIManager.put("TableHeader.foreground", texto());
  }

  public static boolean esOscuro() {
    return oscuro;
  }

  public static void alternar() {
    oscuro = !oscuro;
    PREFERENCIAS.putBoolean("temaOscuro", oscuro);
    instalarTema();
    for (Window ventana : Window.getWindows()) {
      SwingUtilities.updateComponentTreeUI(ventana);
      aplicar(ventana);
      ventana.repaint();
    }
  }

  public static void aplicar(Component componente) {
    // No recorrer la decoración ni sus botones: son responsabilidad de FlatLaf.
    if (componente instanceof RootPaneContainer ventana) {
      ventana
          .getRootPane()
          .putClientProperty("JRootPane.titleBarBackground", new Color(30, 41, 59));
      ventana.getRootPane().putClientProperty("JRootPane.titleBarForeground", Color.WHITE);
      if (componente instanceof Window marco) marco.setIconImage(ICONO);
      ventana.getContentPane().setBackground(fondo());
      aplicar(ventana.getContentPane());
      return;
    }
    if (componente instanceof JSpinner spinner) {
      spinner.setBackground(superficie());
      spinner.setForeground(texto());
      if (spinner.getEditor() instanceof JSpinner.DefaultEditor editor) {
        editor.setBackground(superficie());
        JFormattedTextField campo = editor.getTextField();
        configurarTexto(campo);
        campo.setOpaque(true);
        campo.setBorder(BorderFactory.createEmptyBorder(2, 4, 2, 4));
      }
      return;
    }
    if (componente instanceof JComponent control) {
      Color original = (Color) control.getClientProperty(COLOR_ORIGINAL);
      if (original == null) {
        original = componente.getBackground();
        control.putClientProperty(COLOR_ORIGINAL, original);
      }
      if (componente instanceof AbstractButton boton) {
        boolean neutro =
            original == null
                || (original.getRed() > 180
                    && original.getGreen() > 180
                    && original.getBlue() > 180);
        boton.setBackground(neutro ? superficie() : original);
        boton.setForeground(neutro ? texto() : Color.WHITE);
        boton.setFocusPainted(true);
        // Conservar el UI de FlatLaf para los estados normal, foco y deshabilitado.
        if (boton.getText() != null && boton.getText().startsWith("Tema:")) {
          boton.setText(oscuro ? "Tema: Oscuro" : "Tema: Claro");
          boton.setToolTipText(oscuro ? "Cambiar a tema claro" : "Cambiar a tema oscuro");
        }
        return;
      } else if (componente instanceof JTextComponent campo) {
        configurarTexto(campo);
      } else if (componente instanceof JTable tabla) {
        tabla.setBackground(superficie());
        tabla.setForeground(texto());
        tabla.setGridColor(linea());
        tabla.setSelectionBackground(seleccion());
        tabla.setSelectionForeground(texto());
        tabla.setRowHeight(32);
        if (tabla.getTableHeader() != null) {
          tabla.getTableHeader().setBackground(superficie());
          tabla.getTableHeader().setForeground(texto());
          tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        }
        return;
      } else if (componente instanceof JComboBox<?> combo) {
        combo.setBackground(superficie());
        combo.setForeground(texto());
        return;
      } else if (componente instanceof JList<?> lista) {
        lista.setBackground(superficie());
        lista.setForeground(texto());
        lista.setSelectionBackground(seleccion());
        lista.setSelectionForeground(texto());
        return;
      } else if (componente instanceof JScrollPane scroll) {
        scroll.setBorder(BorderFactory.createLineBorder(linea()));
        scroll.getViewport().setBackground(superficie());
        if (scroll.getViewport().getView() != null) aplicar(scroll.getViewport().getView());
        return;
      } else if (componente instanceof JPanel) {
        componente.setBackground(Color.WHITE.equals(original) ? superficie() : fondo());
        componente.setForeground(texto());
      } else if (componente instanceof JLabel) {
        componente.setForeground(texto());
      }
    }
    if (componente instanceof Container contenedor) {
      for (Component hijo : contenedor.getComponents()) aplicar(hijo);
    }
  }

  private static void configurarTexto(JTextComponent campo) {
    campo.setBackground(superficie());
    campo.setForeground(texto());
    campo.setCaretColor(texto());
    campo.setDisabledTextColor(deshabilitado());
    campo.setSelectionColor(seleccion());
    campo.setSelectedTextColor(texto());
  }
}
