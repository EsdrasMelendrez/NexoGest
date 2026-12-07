package nexogest.vista.util;

import java.text.Normalizer;
import java.util.Locale;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.*;

/** Búsqueda literal sobre la consulta cargada. Nunca modifica los datos de MySQL. */
public final class FiltroTabla {
  private final JTable tabla;
  private final JTextField campo;
  private final JLabel resultado;
  private final TableRowSorter<TableModel> ordenador;

  public FiltroTabla(
      JTable tabla, JTextField campo, JButton buscar, JButton limpiar, JLabel resultado) {
    this.tabla = tabla;
    this.campo = campo;
    this.resultado = resultado;
    ordenador = new TableRowSorter<>(tabla.getModel());
    tabla.setRowSorter(ordenador);
    campo.setToolTipText("Número: ID exacto. Texto: inicio del nombre (por ejemplo, La → Laptop).");
    boolean hayDatos = tabla.getModel().getRowCount() > 0;
    campo.setEnabled(hayDatos);
    buscar.setEnabled(hayDatos);
    limpiar.setEnabled(hayDatos);
    campo
        .getDocument()
        .addDocumentListener(
            new DocumentListener() {
              public void insertUpdate(DocumentEvent e) {
                aplicar();
              }

              public void removeUpdate(DocumentEvent e) {
                aplicar();
              }

              public void changedUpdate(DocumentEvent e) {
                aplicar();
              }
            });
    buscar.addActionListener(e -> aplicar());
    campo.addActionListener(e -> aplicar());
    limpiar.addActionListener(
        e -> {
          campo.setText("");
          tabla.clearSelection();
        });
    tabla
        .getModel()
        .addTableModelListener(
            e ->
                SwingUtilities.invokeLater(
                    () -> {
                      boolean hay = tabla.getModel().getRowCount() > 0;
                      campo.setEnabled(hay);
                      buscar.setEnabled(hay);
                      limpiar.setEnabled(hay);
                      aplicar();
                    }));
  }

  private static String normal(String s) {
    return Normalizer.normalize(s, Normalizer.Form.NFD)
        .replaceAll("\\p{M}", "")
        .toLowerCase(Locale.ROOT);
  }

  private void aplicar() {
    final String q = normal(campo.getText().trim());
    final java.math.BigInteger id = q.matches("[0-9]+") ? new java.math.BigInteger(q) : null;
    tabla.clearSelection();
    ordenador.setRowFilter(
        q.isEmpty()
            ? null
            : new RowFilter<TableModel, Integer>() {
              public boolean include(Entry<? extends TableModel, ? extends Integer> e) {
                if (id != null) {
                  try {
                    return id.equals(new java.math.BigInteger(e.getStringValue(0)));
                  } catch (NumberFormatException ex) {
                    return false;
                  }
                }
                String nombre = "", apellido = "";
                for (int i = 1; i < e.getValueCount(); i++) {
                  String columna = normal(e.getModel().getColumnName(i));
                  String valor = normal(e.getStringValue(i)).trim();
                  if (columna.equals("nombre")) nombre = valor;
                  if (columna.equals("apellido")) apellido = valor;
                  if (java.util.Set.of("nombre", "apellido", "cliente", "vendedor", "sucursal")
                          .contains(columna)
                      && valor.startsWith(q)) return true;
                }
                return !nombre.isEmpty() && (nombre + " " + apellido).trim().startsWith(q);
              }
            });
    resultado.setText(
        tabla.getRowCount()
            + " de "
            + tabla.getModel().getRowCount()
            + " registros · ID exacto / inicio del nombre");
  }
}
