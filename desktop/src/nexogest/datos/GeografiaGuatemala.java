package nexogest.datos;

import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/** Catálogo de referencia local; no contiene sucursales ni datos de clientes. */
public final class GeografiaGuatemala {
  private static final JSONObject DATOS = cargar();

  private static JSONObject cargar() {
    try (var entrada =
        GeografiaGuatemala.class.getResourceAsStream("/nexogest/recursos/datos/guatemala.json")) {
      if (entrada == null) throw new IllegalStateException("Falta guatemala.json");
      return new JSONObject(new String(entrada.readAllBytes(), StandardCharsets.UTF_8));
    } catch (Exception e) {
      throw new IllegalStateException("No se pudo leer el catálogo geográfico", e);
    }
  }

  public static String[] departamentos() {
    return DATOS.keySet().stream().sorted().toArray(String[]::new);
  }

  public static String[] municipios(String departamento) {
    var a = DATOS.optJSONArray(departamento);
    if (a == null) return new String[0];
    return a.toList().stream().map(Object::toString).sorted().toArray(String[]::new);
  }
}
