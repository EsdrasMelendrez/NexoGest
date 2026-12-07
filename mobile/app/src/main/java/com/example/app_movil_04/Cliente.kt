package com.example.app_movil_04

import org.json.JSONObject

/** Un cliente recibido de MySQL a través de la API. El ID lo genera MySQL. */
data class Cliente(
    val id: Int,
    val nombre: String,
    val nit: String,
    val telefono: String,
    val correo: String
) {
    // La API utiliza email; la pantalla utiliza la etiqueta Correo.
    fun datosParaApi(): JSONObject = JSONObject()
        .put("nombre", nombre).put("nit", nit.ifBlank { "CF" })
        .put("telefono", telefono).put("email", correo)

    companion object {
        fun desdeJson(objeto: JSONObject): Cliente = Cliente(
            objeto.getInt("id_cliente"), texto(objeto, "nombre"),
            texto(objeto, "nit"), texto(objeto, "telefono"), texto(objeto, "email")
        )
        private fun texto(objeto: JSONObject, campo: String): String =
            if (objeto.isNull(campo)) "" else objeto.optString(campo, "")
    }
}
