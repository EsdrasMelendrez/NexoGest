package com.example.app_movil_04

import android.text.InputType
import android.view.View
import android.widget.*
import org.json.JSONObject
import java.text.Normalizer
import java.util.Locale

class CatalogoActivity : Pantalla() {
    private lateinit var modulo: String
    private lateinit var ruta: String
    private lateinit var llave: String
    private lateinit var codigo: TextView
    private lateinit var registros: LinearLayout
    private lateinit var resumen: TextView
    private lateinit var guardar: Button
    private lateinit var editar: Button
    private lateinit var eliminar: Button
    private val campos = linkedMapOf<String, EditText>()
    private var seleccionado: JSONObject? = null
    private var filas = emptyList<JSONObject>()
    private var sucursales = emptyList<JSONObject>()
    private lateinit var sucursal: Spinner
    private lateinit var departamento: Spinner
    private lateinit var municipio: Spinner
    private lateinit var geografia: JSONObject
    private var municipioPendiente: String? = null
    private var consulta = ""
    private var cargado = false
    private lateinit var busqueda: EditText

    override fun construir() {
        modulo = intent.getStringExtra("modulo") ?: "Productos"
        ruta = modulo.lowercase(Locale.ROOT)
        llave = when(ruta) {
            "productos" -> "id_producto"
            "vendedores" -> "id_usuario"
            "sucursales" -> "id_sucursal"
            else -> throw IllegalArgumentException("Catálogo desconocido.")
        }
        titulo(modulo)
        etiqueta(when(ruta) { "productos" -> "Precios, existencias y catálogo"; "vendedores" -> "Tu equipo y sus sucursales"; else -> "Ubicaciones y datos de contacto" })
        tarjeta("Datos del " + when(ruta) { "productos" -> "producto"; "vendedores" -> "vendedor"; else -> "establecimiento" })
        codigo = etiqueta("Nuevo registro · ID automático")
        agregar("nombre","Nombre")
        when(ruta) {
            "productos" -> {
                val moneda = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
                agregar("precio_venta","Precio de venta (Q)", moneda)
                agregar("costo","Costo de compra (Q)", moneda)
                agregar("stock","Stock", InputType.TYPE_CLASS_NUMBER)
            }
            "vendedores" -> {
                agregar("apellido","Apellido"); agregar("telefono","Teléfono",InputType.TYPE_CLASS_PHONE)
                agregar("email","Correo electrónico",InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS)
                sucursal = selector("Sucursal")
                boton("Cargar sucursales") {
                    tarea({ lista("sucursales") }) { datos ->
                        val id = sucursales.getOrNull(sucursal.selectedItemPosition)?.optInt("id_sucursal")
                        sucursales = datos
                        opciones(sucursal, datos.map { it.texto("nombre") })
                        sucursal.setSelection(datos.indexOfFirst { it.optInt("id_sucursal") == id }.coerceAtLeast(0))
                    }
                }
            }
            "sucursales" -> {
                geografia = JSONObject(assets.open("guatemala.json").bufferedReader().use { it.readText() })
                departamento = selector("Departamento"); municipio = selector("Municipio")
                opciones(departamento,geografia.keys().asSequence().sorted().toList())
                departamento.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) { actualizarMunicipios() }
                    override fun onNothingSelected(p: AdapterView<*>?) {}
                }
                agregar("direccion","Dirección"); agregar("telefono","Teléfono",InputType.TYPE_CLASS_PHONE)
            }
        }
        val nuevo = boton("Nuevo") { formulario(null) }
        guardar = boton("Guardar") { escribir(false) }
        editar = boton("Actualizar") { escribir(true) }
        eliminar = boton("Eliminar") {
            seleccionado?.let { fila ->
                val id = fila.getInt(llave)
                confirmar("¿Eliminar «" + fila.texto("nombre") + "»?") {
                    tarea({ api.solicitar("DELETE", "$ruta/$id") }) { limpiarConsulta() }
                }
            }
        }
        pareja(nuevo, guardar)
        pareja(editar, eliminar)
        tarjeta("Consultar " + ruta)
        busqueda = campo("Buscar por ID exacto o inicio del nombre")
        val filtrar = boton("Buscar") { require(cargado) { "Primero pulsa Listar todos." }; consulta = busqueda.text.toString().trim(); dibujar() }
        val listar = boton("Listar todos") { consulta = ""; busqueda.text.clear(); cargar() }
        pareja(filtrar, listar)
        resumen = etiqueta("")
        registros = LinearLayout(this).also { it.orientation = LinearLayout.VERTICAL; contenido.addView(it) }
        limpiarConsulta()
        (recuperarBorrador() as? Borrador)?.let { previo ->
            sucursales = previo.sedes
            if (ruta == "vendedores") opciones(sucursal,sucursales.map { it.texto("nombre") })
            filas = previo.filas; cargado = previo.cargado; consulta = previo.consulta
            formulario(previo.seleccionado)
            previo.campos.forEach { (k,v) -> campos[k]?.setText(v) }
            busqueda.setText(previo.busqueda)
            if (ruta == "vendedores") sucursal.setSelection(previo.sede)
            if (ruta == "sucursales") {
                municipioPendiente = previo.municipio
                departamento.setSelection(previo.departamento)
                actualizarMunicipios()
            }
            if (cargado) dibujar()
        }
    }
    private data class Borrador(val campos: Map<String,String>, val filas: List<JSONObject>, val sedes: List<JSONObject>,
        val seleccionado: JSONObject?, val cargado: Boolean, val consulta: String, val busqueda: String,
        val sede: Int, val departamento: Int, val municipio: String?)
    override fun capturarBorrador(): Any? {
        if (!::busqueda.isInitialized) return null
        return Borrador(campos.mapValues { it.value.text.toString() }, filas, sucursales, seleccionado,
            cargado, consulta, busqueda.text.toString(), if (::sucursal.isInitialized) sucursal.selectedItemPosition else -1,
            if (::departamento.isInitialized) departamento.selectedItemPosition else -1,
            if (::municipio.isInitialized) municipio.selectedItem?.toString() else null)
    }
    private fun limpiarConsulta() {
        filas = emptyList(); cargado = false; consulta = ""; busqueda.text.clear()
        registros.removeAllViews(); registros.visibility = View.GONE
        resumen.text = "Pulsa Listar todos para consultar los registros."
        formulario(null)
    }

    private fun agregar(k: String, nombre: String, tipo: Int = InputType.TYPE_CLASS_TEXT) {
        campos[k] = campo(nombre,tipo)
    }

    private fun cargar() {
        tarea({
            val sedes = if (ruta == "vendedores") lista("sucursales") else emptyList()
            sedes to lista(ruta)
        }) { (sedes, datos) ->
            sucursales = sedes
            if (ruta == "vendedores") opciones(sucursal,sedes.map { it.texto("nombre") })
            cargado = true
            filas = datos
            formulario(seleccionado?.let { anterior -> datos.find { it.getInt(llave) == anterior.getInt(llave) } })
            dibujar()
        }
    }

    private fun formulario(fila: JSONObject?) {
        seleccionado = fila
        codigo.text = if (fila == null) "Nuevo registro · ID automático" else "Editando ID " + fila.getInt(llave)
        guardar.isEnabled = fila == null; editar.isEnabled = fila != null; eliminar.isEnabled = fila != null
        campos.forEach { (key, edit) -> edit.setText(fila?.texto(key).orEmpty()) }
        if (ruta == "vendedores" && sucursales.isNotEmpty()) {
            sucursal.setSelection(sucursales.indexOfFirst { it.optInt("id_sucursal") == fila?.optInt("id_sucursal") }.coerceAtLeast(0))
        }
        if (ruta == "sucursales") {
            val nombres = (0 until departamento.count).map { departamento.getItemAtPosition(it).toString() }
            municipioPendiente = fila?.texto("municipio")
            departamento.setSelection(nombres.indexOf(fila?.texto("departamento")).coerceAtLeast(0))
            actualizarMunicipios()
        }
        arriba()
    }
    private fun actualizarMunicipios() {
        val depto = departamento.selectedItem?.toString() ?: return
        val datos = geografia.optJSONArray(depto) ?: return
        val nombres = (0 until datos.length()).map { datos.getString(it) }.sorted()
        val preferido = municipioPendiente ?: municipio.selectedItem?.toString()
        opciones(municipio, nombres); municipio.setSelection(nombres.indexOf(preferido).coerceAtLeast(0))
        municipioPendiente = null
    }
    private fun normal(s: String) = Normalizer.normalize(s, Normalizer.Form.NFD)
        .replace(Regex("\\p{M}+"),"").lowercase(Locale.ROOT)

    private fun dibujar() {
        registros.visibility = View.VISIBLE
        registros.removeAllViews()
        val q = normal(consulta)
        val datos = filas.filter {
            if (q.isEmpty()) true else if (q.all(Char::isDigit)) it.optInt(llave) == q.toIntOrNull()
            else listOf(it.texto("nombre"), it.texto("apellido"), it.texto("nombre") + " " + it.texto("apellido"))
                .any { valor -> normal(valor).startsWith(q) }
        }
        resumen.text = "${datos.size} de ${filas.size} registros · Toca uno para editarlo"
        for (fila in datos) {
            val descripcion = when(ruta) {
                "productos" -> "Q" + fila.texto("precio_venta") + " · Stock " + fila.texto("stock")
                "vendedores" -> listOf(fila.texto("apellido"),fila.texto("email")).filter { it.isNotBlank() }.joinToString(" · ")
                else -> listOf(fila.texto("municipio"),fila.texto("departamento")).joinToString(", ")
            }
            registros.addView(filaResultado().apply {
                isAllCaps = false; text = "#${fila.getInt(llave)}  ${fila.texto("nombre")}\n$descripcion"
                setOnClickListener { formulario(fila) }
            })
        }
    }
    private fun escribir(modificar: Boolean) {
        val body = JSONObject()
        campos.forEach { (key, campo) ->
            body.put(key, campo.text.toString().trim())
        }
        require(body.getString("nombre").isNotBlank()) { "Escribe el nombre." }
        when(ruta) {
            "productos" -> {
                for (k in listOf("precio_venta","costo")) {
                    val importe = body.getString(k).replace(',','.').toBigDecimalOrNull()
                    require(importe != null && importe.signum() >= 0 && importe.scale() <= 2) { "Ingresa un precio y un costo válidos." }
                    body.put(k,importe.toPlainString())
                }
                val stock = body.getString("stock").toIntOrNull()
                require(stock != null && stock >= 0) { "Ingresa el stock en unidades." }
                body.put("stock",stock)
            }
            "vendedores" -> {
                val sede = sucursales.getOrNull(sucursal.selectedItemPosition)
                require(sede != null) { "Selecciona una sucursal." }
                body.put("id_sucursal",sede.getInt("id_sucursal"))
            }
            "sucursales" -> {
                require(municipio.selectedItem != null) { "Selecciona un municipio." }
                body.put("departamento",departamento.selectedItem.toString())
                body.put("municipio",municipio.selectedItem.toString())
            }
        }
        val recurso = if (modificar) "$ruta/${requireNotNull(seleccionado).getInt(llave)}" else ruta
        tarea({ api.solicitar(if (modificar) "PUT" else "POST",recurso,body) }) {
            Toast.makeText(this,"Registro guardado.",Toast.LENGTH_SHORT).show()
            limpiarConsulta()
        }
    }
}
