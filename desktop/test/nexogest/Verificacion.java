package nexogest;

import com.sun.net.httpserver.HttpServer;
import java.awt.Color;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.prefs.Preferences;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import nexogest.datos.GeografiaGuatemala;
import nexogest.servicios.ApiClient;
import nexogest.tema.TemaVisual;
import nexogest.vista.*;
import nexogest.vista.util.FiltroTabla;

/** Pruebas locales: no se conectan a la API real ni modifican sus registros. */
public final class Verificacion {
  private static int comprobaciones;

  private static void comprobar(boolean condicion, String mensaje) {
    if (!condicion) throw new AssertionError(mensaje);
    comprobaciones++;
  }

  public static void main(String[] args) throws Exception {
    Preferences preferencias = Preferences.userRoot().node("nexogest/tema");
    String anterior = preferencias.get("temaOscuro", null);
    try {
      SwingUtilities.invokeAndWait(
          () -> {
            TemaVisual.iniciar();
            JPanel[] vistas = {
              new InicioView(),
              new ClientesView(),
              new ProductosView(),
              new VendedoresView(),
              new SucursalesView(),
              new HistorialVentasView()
            };
            VentasView ventas = new VentasView();
            for (int i = 0; i < 2; i++) {
              for (JPanel vista : vistas) TemaVisual.aplicar(vista);
              TemaVisual.aplicar(ventas);
              JFormattedTextField campo =
                  ((JSpinner.DefaultEditor) ventas.spnCantidad.getEditor()).getTextField();
              comprobar(
                  !campo.getBackground().equals(campo.getForeground()), "Contraste de cantidad");
              comprobar(
                  ventas.spnCantidad.getUI().getClass().getName().contains("flatlaf"),
                  "UI de cantidad");
              comprobar(
                  ventas.cmbProducto.getUI().getClass().getName().contains("flatlaf"),
                  "UI del selector");
              comprobar(
                  UIManager.getColor("Button.disabledBackground")
                      .equals(TemaVisual.esOscuro() ? new Color(30, 41, 59) : Color.WHITE),
                  "Botón deshabilitado");
              ventas.spnCantidad.setValue(2);
              comprobar(
                  ((Number) ventas.spnCantidad.getNextValue()).intValue() == 3,
                  "Aumentar cantidad");
              comprobar(
                  ((Number) ventas.spnCantidad.getPreviousValue()).intValue() == 1,
                  "Disminuir cantidad");
              TemaVisual.alternar();
              for (JPanel vista : vistas) SwingUtilities.updateComponentTreeUI(vista);
              SwingUtilities.updateComponentTreeUI(ventas);
            }
            JTable tabla =
                new JTable(
                    new DefaultTableModel(
                        new Object[][] {{1, "Esdras"}, {2, "Esteban"}, {3, "Éster"}, {4, "Carlos"}},
                        new String[] {"ID", "Nombre"}));
            JTextField buscar = new JTextField();
            JButton limpiar = new JButton();
            new FiltroTabla(tabla, buscar, new JButton(), limpiar, new JLabel());
            buscar.setText("es");
            comprobar(tabla.getRowCount() == 3, "Prefijo y acentos");
            buscar.setText("02");
            comprobar(
                tabla.getRowCount() == 1 && tabla.getValueAt(0, 1).equals("Esteban"), "ID exacto");
            buscar.setText(".*");
            comprobar(tabla.getRowCount() == 0, "Búsqueda literal");
            limpiar.doClick();
            comprobar(tabla.getRowCount() == 4, "Limpiar búsqueda");
            comprobar(GeografiaGuatemala.departamentos().length == 22, "Catálogo geográfico");
          });
      probarHttp();
      System.out.println("OK: " + comprobaciones + " comprobaciones.");
    } finally {
      if (anterior == null) preferencias.remove("temaOscuro");
      else preferencias.put("temaOscuro", anterior);
    }
  }

  private static void probarHttp() throws Exception {
    HttpServer servidor = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    servidor.createContext(
        "/api/prueba",
        intercambio -> {
          String metodo = intercambio.getRequestMethod();
          String cuerpo =
              new String(intercambio.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
          int estado = metodo.equals("POST") ? 201 : metodo.equals("DELETE") ? 204 : 200;
          byte[] respuesta = (metodo + ":" + cuerpo).getBytes(StandardCharsets.UTF_8);
          intercambio.sendResponseHeaders(estado, estado == 204 ? -1 : respuesta.length);
          if (estado != 204) intercambio.getResponseBody().write(respuesta);
          intercambio.close();
        });
    servidor.createContext(
        "/api/error",
        intercambio -> {
          byte[] respuesta = "{\"mensaje\":\"Dato inválido\"}".getBytes(StandardCharsets.UTF_8);
          intercambio.sendResponseHeaders(400, respuesta.length);
          intercambio.getResponseBody().write(respuesta);
          intercambio.close();
        });
    String anterior = System.getProperty("nexogest.api.url");
    servidor.start();
    try {
      System.setProperty(
          "nexogest.api.url", "http://127.0.0.1:" + servidor.getAddress().getPort() + "/api/");
      String url = ApiClient.url("/prueba");
      comprobar(ApiClient.get(url).equals("GET:"), "GET");
      comprobar(ApiClient.post(url, "{}").equals("POST:{}"), "POST");
      comprobar(ApiClient.put(url, "{}").equals("PUT:{}"), "PUT");
      comprobar(ApiClient.delete(url).isEmpty(), "DELETE 204");
      try {
        ApiClient.get(ApiClient.url("error"));
        throw new AssertionError("HTTP 400 aceptado");
      } catch (java.io.IOException e) {
        comprobar(e.getMessage().contains("Dato inválido"), "Mensaje de error HTTP");
      }
    } finally {
      servidor.stop(0);
      if (anterior == null) System.clearProperty("nexogest.api.url");
      else System.setProperty("nexogest.api.url", anterior);
    }
  }
}
