package com.example.app_movil_04.servicios

import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URI
import java.net.URL

class ApiException(val codigo: Int, mensaje: String) : IOException(mensaje)

/** No contiene usuarios de MySQL. Solo realiza peticiones HTTP a Node/Express. */
class ApiClient(direccion: String) {
    private val base = normalizarUrl(direccion)

    fun solicitar(metodo: String, ruta: String, datos: JSONObject? = null): JSONObject {
        val conexion = URL("$base/$ruta").openConnection() as HttpURLConnection
        try {
            conexion.requestMethod = metodo
            conexion.connectTimeout = 10000
            conexion.readTimeout = 15000
            conexion.instanceFollowRedirects = false
            conexion.setRequestProperty("Accept", "application/json")
            if (datos != null) {
                conexion.doOutput = true
                conexion.setRequestProperty("Content-Type", "application/json; charset=UTF-8")
                conexion.outputStream.use { it.write(datos.toString().toByteArray(Charsets.UTF_8)) }
            }
            val codigo = conexion.responseCode
            val flujo = if (codigo in 200..299) conexion.inputStream else conexion.errorStream
            val texto = flujo?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()
            val json = try { JSONObject(texto) } catch (_: Exception) { null }
            if (codigo !in 200..299) {
                throw ApiException(codigo, "HTTP $codigo: " +
                    (json?.optString("mensaje")?.takeIf { it.isNotBlank() }
                        ?: "La API rechazó la solicitud. Revisa la dirección y la terminal de Node."))
            }
            if (codigo == 204) return JSONObject().put("ok", true)
            if (json == null) throw IOException("El servidor no devolvió JSON. Comprueba que la dirección termina en /api.")
            if (!json.optBoolean("ok", false)) {
                throw ApiException(codigo, json.optString("mensaje", "La API indicó un error."))
            }
            return json
        } finally {
            conexion.disconnect()
        }
    }

    companion object {
        const val URL_EMULADOR = "http://10.0.2.2:3010/api"
        fun normalizarUrl(valor: String): String {
            val texto = valor.trim().trimEnd('/')
            val uri = try { URI(texto) } catch (_: Exception) {
                throw IllegalArgumentException("Escribe una URL válida, por ejemplo $URL_EMULADOR")
            }
            require(uri.scheme in listOf("http", "https") && !uri.host.isNullOrBlank()) {
                "La dirección debe comenzar con http:// o https:// y tener un servidor."
            }
            require(uri.userInfo == null && uri.query == null && uri.fragment == null) {
                "No incluyas contraseñas, parámetros ni fragmentos en la URL."
            }
            require(uri.port == -1 || uri.port in 1..65535) { "Puerto inválido." }
            require(uri.path.isNullOrEmpty() || uri.path == "/api") { "Utiliza la dirección base terminada en /api, no /clientes." }
            return if (uri.path.isNullOrEmpty()) "$texto/api" else texto
        }
    }
}
