package nexogest.vista.util;

import java.awt.BorderLayout;
import javax.swing.JPanel;

/** Mantiene el ancho disponible y permite desplazar formularios altos. */
public final class PanelAdaptable extends javax.swing.JPanel implements javax.swing.Scrollable {
  public PanelAdaptable(JPanel vista) {
    super(new BorderLayout());
    add(vista, BorderLayout.CENTER);
  }

  public java.awt.Dimension getPreferredScrollableViewportSize() {
    return getPreferredSize();
  }

  public int getScrollableUnitIncrement(java.awt.Rectangle r, int orientacion, int direccion) {
    return 18;
  }

  public int getScrollableBlockIncrement(java.awt.Rectangle r, int orientacion, int direccion) {
    return Math.max(18, r.height - 36);
  }

  public boolean getScrollableTracksViewportWidth() {
    return true;
  }

  public boolean getScrollableTracksViewportHeight() {
    return getParent() != null && getParent().getHeight() >= getMinimumSize().height;
  }
}
