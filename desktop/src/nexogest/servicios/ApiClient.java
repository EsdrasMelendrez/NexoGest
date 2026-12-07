package nexogest.servicios;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/** Cliente HTTP reutilizable. Las solicitudes se ejecutan desde los SwingWorker. */
public final class ApiClient {
  public static int usuarioActual;
  private static final HttpClient CLIENTE =
      HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
  private static final Duration TIEMPO_LIMITE = Duration.ofSeconds(15);

  private ApiClient() {}

  public static String url(String ruta) {
    // Mantener compatibilidad con las instalaciones que ya usan pos.api.url.
    String base =
        System.getProperty(
            "nexogest.api.url", System.getProperty("pos.api.url", "http://localhost:3010/api"));
    return base.replaceAll("/+$", "") + "/" + ruta.replaceAll("^/+", "");
  }

  public static String get(String url) throws IOException, InterruptedException {
    return enviar(url, "GET", null, Set.of(200));
  }

  public static String post(String url, String datos) throws IOException, InterruptedException {
    return enviar(url, "POST", datos, Set.of(200, 201));
  }

  public static String put(String url, String datos) throws IOException, InterruptedException {
    return enviar(url, "PUT", datos, Set.of(200, 204));
  }

  public static String delete(String url) throws IOException, InterruptedException {
    return enviar(url, "DELETE", null, Set.of(200, 204));
  }

  private static String enviar(String url, String metodo, String datos, Set<Integer> estados)
      throws IOException, InterruptedException {
    HttpRequest.Builder solicitud =
        HttpRequest.newBuilder(URI.create(url))
            .timeout(TIEMPO_LIMITE)
            .header("Accept", "application/json");
    HttpRequest.BodyPublisher cuerpo = HttpRequest.BodyPublishers.noBody();
    if (datos != null) {
      solicitud.header("Content-Type", "application/json");
      cuerpo = HttpRequest.BodyPublishers.ofString(datos);
    }
    HttpResponse<String> respuesta;
    try {
      respuesta =
          CLIENTE.send(
              solicitud.method(metodo, cuerpo).build(), HttpResponse.BodyHandlers.ofString());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw e;
    }
    if (!estados.contains(respuesta.statusCode())) throw errorRespuesta(respuesta);
    return respuesta.body();
  }

  private static IOException errorRespuesta(HttpResponse<String> respuesta) {
    String mensaje = "No se pudo completar la solicitud al servidor.";
    try {
      mensaje = new JSONObject(respuesta.body()).optString("mensaje", mensaje);
    } catch (JSONException e) {
      // El servidor puede devolver HTML o una respuesta vacía.
    }
    return new IOException("HTTP " + respuesta.statusCode() + ": " + mensaje);
  }
}
