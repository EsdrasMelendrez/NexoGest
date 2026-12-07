package com.example.app_movil_04.servicios

import com.example.app_movil_04.Cliente
import java.text.Normalizer
import java.util.Locale

/** Cada operación lee o escribe en la API; no existe una base de datos interna. */
class ClienteRepository(private val api: ApiClient) {
    fun listar(): List<Cliente> {
        val filas = api.solicitar("GET", "clientes").getJSONArray("data")
        return List(filas.length()) { Cliente.desdeJson(filas.getJSONObject(it)) }
    }
    fun obtener(id: Int): Cliente = Cliente.desdeJson(
        api.solicitar("GET", "clientes/$id").getJSONObject("data")
    )
    fun crear(cliente: Cliente): Int = api.solicitar("POST", "clientes", cliente.datosParaApi())
        .getJSONObject("data").getInt("id_cliente")
    fun actualizar(cliente: Cliente) {
        require(cliente.id > 0) { "Selecciona un cliente." }
        // Se omite direccion: la API anterior conserva su valor al actualizar.
        api.solicitar("PUT", "clientes/${cliente.id}", cliente.datosParaApi())
    }
    fun eliminar(id: Int) { api.solicitar("DELETE", "clientes/$id") }

    fun buscar(criterio: Int, consulta: String): List<Cliente> {
        val valor = consulta.trim()
        require(valor.isNotEmpty()) { "Escribe lo que deseas buscar." }
        if (criterio == 0) {
            val id = valor.toIntOrNull()
            require(id != null && id > 0) { "El ID debe ser un número entero mayor que cero." }
            return try { listOf(obtener(id)) } catch (error: ApiException) {
                if (error.codigo == 404) emptyList() else throw error
            }
        }
        require(criterio in 1..2) { "Criterio desconocido." }
        return filtrar(listar(), criterio, valor)
    }

    companion object {
        private fun normalizar(valor: String): String = Normalizer.normalize(valor.trim(), Normalizer.Form.NFD)
            .replace(Regex("\\p{M}"), "").lowercase(Locale.ROOT)
        fun filtrar(clientes: List<Cliente>, criterio: Int, consulta: String): List<Cliente> {
            val q = normalizar(consulta)
            return clientes.filter {
                if (criterio == 2) normalizar(it.nit) == q else normalizar(it.nombre).startsWith(q)
            }
        }
    }
}
