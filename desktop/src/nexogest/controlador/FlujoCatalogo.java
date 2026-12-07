package nexogest.controlador;

import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/** Estado de creación/edición compartido por los catálogos. */
public final class FlujoCatalogo {
  private FlujoCatalogo() {}

  public static void configurar(
      JTable tabla,
      JTextField codigo,
      JButton nuevo,
      JButton guardar,
      JButton editar,
      JButton eliminar,
      Runnable limpiar) {
    ((DefaultTableModel) tabla.getModel()).setRowCount(0);
    tabla.setColumnSelectionAllowed(false);
    tabla.setRowSelectionAllowed(true);
    tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    nuevo.setToolTipText("Deseleccionar y limpiar los campos para un nuevo registro");
    guardar.setToolTipText("Guardar un registro nuevo");
    editar.setToolTipText("Guardar los cambios del registro seleccionado");
    Runnable actualizarEstado =
        () -> {
          boolean seleccionado = tabla.getSelectedRow() >= 0;
          guardar.setEnabled(!seleccionado);
          editar.setEnabled(seleccionado);
          eliminar.setEnabled(seleccionado);
          codigo.setEditable(!seleccionado);
        };
    tabla
        .getSelectionModel()
        .addListSelectionListener(
            e -> {
              if (!e.getValueIsAdjusting()) actualizarEstado.run();
            });
    nuevo.addActionListener(
        e -> {
          tabla.clearSelection();
          limpiar.run();
          actualizarEstado.run();
          codigo.requestFocusInWindow();
        });
    actualizarEstado.run();
  }
}
