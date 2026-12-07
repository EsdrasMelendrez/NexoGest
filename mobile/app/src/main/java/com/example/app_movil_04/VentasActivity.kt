package com.example.app_movil_04

import android.text.InputType
import android.view.View
import android.widget.*
import android.content.Intent
import android.app.Activity
import androidx.activity.result.contract.ActivityResultContracts
import org.json.JSONArray
import org.json.JSONObject
import java.math.BigDecimal

class VentasActivity : Pantalla() {
    private data class Linea(val id: Int, val nombre: String, var cantidad: Int, val precio: BigDecimal)
    private val detalle = linkedMapOf<Int,Linea>()
    private var venta: JSONObject? = null
    private var clientes = emptyList<JSONObject>()
    private var vendedores = emptyList<JSONObject>()
    private var productos = emptyList<JSONObject>()
    private var sedes = emptyList<JSONObject>()
    private var sedeOriginal: Int? = null
    private lateinit var cliente: Spinner
    private lateinit var vendedor: Spinner
    private lateinit var producto: Spinner
    private lateinit var pago: Spinner
    private lateinit var estado: Spinner
    private lateinit var sede: TextView
    private lateinit var cantidad: EditText
    private lateinit var lineas: LinearLayout
    private lateinit var total: TextView
    private lateinit var encabezado: TextView
    private lateinit var guardar: Button
    private lateinit var editar: Button
    private lateinit var borrar: Button

    private val historial = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { resultado ->
        val datos = resultado.data
        if (resultado.resultCode == Activity.RESULT_OK && datos != null) {
            if (datos.getIntExtra(HistorialVentasActivity.BORRADA, -1) == venta?.optInt("id_venta")) nueva()
            val id = datos.getIntExtra(HistorialVentasActivity.EDITAR, -1)
            if (id > 0) {
                val editarVenta = {
                    if (clientes.isEmpty() || vendedores.isEmpty() || productos.isEmpty()) cargarListas { abrir(id) }
                    else abrir(id)
                }
                if (detalle.isEmpty()) editarVenta()
                else confirmar("¿Reemplazar el detalle actual con la venta #$id?") { editarVenta() }
            }
        }
    }

    override fun construir() {
        titulo("Ventas")
        etiqueta("Registra productos, cantidades y pagos")
        tarjeta("Datos de la venta")
        encabezado = etiqueta("Nueva venta")
        boton("Cargar listas") { cargarListas() }
        cliente = selector("Cliente"); vendedor = selector("Vendedor")
        sede = etiqueta("Sucursal")
        vendedor.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) { pintarSucursal() }
            override fun onNothingSelected(p: AdapterView<*>?) { pintarSucursal() }
        }
        pago = selector("Método de pago"); opciones(pago,listOf("EFECTIVO","TARJETA","TRANSFERENCIA"))
        estado = selector("Estado"); opciones(estado,listOf("COMPLETADA","ANULADA"))
        tarjeta("Productos")
        producto = selector("Producto")
        cantidad = campo("Cantidad", InputType.TYPE_CLASS_NUMBER).apply { setText("1") }
        val envoltura = generateSequence(cantidad.parent) { it.parent }
            .filterIsInstance<com.google.android.material.textfield.TextInputLayout>().first()
        contenido.removeView(envoltura)
        val ajuste = LinearLayout(this).apply { gravity=android.view.Gravity.CENTER_VERTICAL }
        fun paso(texto: String, cambio: Int) = filaResultado().apply {
            text=texto; textSize=24f; gravity=android.view.Gravity.CENTER
            setPadding(0,0,0,0); minWidth=0; minimumWidth=0
            contentDescription=if(cambio>0) "Aumentar cantidad" else "Disminuir cantidad"
            setOnClickListener {
                val valor=(cantidad.text.toString().toIntOrNull() ?: 1).toLong()
                cantidad.setText((valor+cambio).coerceIn(1L,Int.MAX_VALUE.toLong()).toString())
            }
        }
        ajuste.addView(paso("−",-1),LinearLayout.LayoutParams(dp(52),dp(60)))
        cantidad.gravity=android.view.Gravity.CENTER
        ajuste.addView(envoltura,LinearLayout.LayoutParams(0,-2,1f).apply { marginStart=dp(10); marginEnd=dp(10) })
        ajuste.addView(paso("+",1),LinearLayout.LayoutParams(dp(52),dp(60)))
        contenido.addView(ajuste,LinearLayout.LayoutParams(-1,-2).apply { topMargin=dp(8) })
        boton("Agregar producto") { agregar() }
        lineas = LinearLayout(this).also { it.orientation = LinearLayout.VERTICAL; contenido.addView(it) }
        total = etiqueta("",26f).apply { setTypeface(null,android.graphics.Typeface.BOLD); setTextColor(Diseno.color(this@VentasActivity,R.color.ng_primary)) }
        tarjeta("Confirmar venta")
        val nuevaVenta = boton("Nueva venta") { if (detalle.isEmpty()) nueva() else confirmar("¿Descartar este formulario e iniciar una venta?") { nueva() } }
        guardar = boton("Registrar venta") { enviar(false) }
        editar = boton("Actualizar venta") { enviar(true) }
        borrar = boton("Eliminar venta") {
            val original = requireNotNull(venta)
            confirmar("¿Eliminar la venta #${original.getInt("id_venta")}?") {
                tarea({ api.solicitar("DELETE","ventas/${original.getInt("id_venta")}?version=${original.getInt("version")}") }) {
                    Toast.makeText(this,"Venta eliminada.",Toast.LENGTH_SHORT).show(); nueva(); clientes = emptyList(); vendedores = emptyList(); productos = emptyList(); sedes = emptyList(); llenarSelectores(); pintarSucursal()
                }
            }
        }
        pareja(nuevaVenta, guardar)
        pareja(editar, borrar)
        boton("Historial de ventas") {
            historial.launch(Intent(this, HistorialVentasActivity::class.java)
                .putExtra(HistorialVentasActivity.EN_FORMULARIO, venta?.optInt("id_venta") ?: -1))
        }
        val previo = recuperarBorrador() as? Borrador
        if (previo != null) {
            clientes = previo.listas[0]; vendedores = previo.listas[1]; productos = previo.listas[2]; sedes = previo.listas[3]
            llenarSelectores()
            venta = previo.venta; sedeOriginal = previo.sede
            previo.lineas.forEach { detalle[it.id] = it }
            listOf(cliente,vendedor,producto,pago,estado).zip(previo.indices).forEach { (s,i) -> s.setSelection(i) }
            cantidad.setText(previo.cantidad)
            pintarSucursal()
        }
        pintar()
    }
    private fun cargarListas(alTerminar: () -> Unit = {}) {
        val idCliente = clientes.getOrNull(cliente.selectedItemPosition)?.optInt("id_cliente")
        val idVendedor = vendedores.getOrNull(vendedor.selectedItemPosition)?.optInt("id_usuario")
        val idProducto = productos.getOrNull(producto.selectedItemPosition)?.optInt("id_producto")
        tarea({ listOf(lista("clientes"),lista("vendedores"),lista("productos"),lista("sucursales")) }) { datos ->
            clientes = datos[0]; vendedores = datos[1]; productos = datos[2]; sedes = datos[3]
            llenarSelectores()
            if (idCliente != null) elegir(cliente,clientes,"id_cliente",idCliente)
            if (idVendedor != null) elegir(vendedor,vendedores,"id_usuario",idVendedor)
            if (idProducto != null) elegir(producto,productos,"id_producto",idProducto)
            pintarSucursal(); pintar(); alTerminar()
        }
    }
    private data class Borrador(val listas: List<List<JSONObject>>, val indices: List<Int>,
        val venta: JSONObject?, val sede: Int?, val lineas: List<Linea>, val cantidad: String)
    override fun capturarBorrador(): Any? {
        if (!::cantidad.isInitialized) return null
        return Borrador(listOf(clientes,vendedores,productos,sedes),
            listOf(cliente,vendedor,producto,pago,estado).map { it.selectedItemPosition },
            venta,sedeOriginal,detalle.values.toList(),cantidad.text.toString())
    }
    private fun llenarSelectores() {
            opciones(cliente, clientes.map { "#${it.getInt("id_cliente")} · ${it.texto("nombre")}" })
            opciones(vendedor, vendedores.map { "${it.texto("nombre")} ${it.texto("apellido")}" })
            opciones(producto, productos.map { "${it.texto("nombre")} · Q${it.texto("precio_venta")} · Stock ${it.optInt("stock")}" })
    }
    private fun elegir(s: Spinner, filas: List<JSONObject>, key: String, id: Int) {
        s.setSelection(filas.indexOfFirst { it.optInt(key) == id })
    }
    private fun idSede(): Int? {
        val fila = vendedores.getOrNull(vendedor.selectedItemPosition) ?: return null
        // Una venta histórica conserva la sucursal al conservar el vendedor.
        if (fila.getInt("id_usuario") == venta?.optInt("id_vendedor")) return sedeOriginal
        return fila.optInt("id_sucursal").takeIf { it > 0 }
    }
    private fun pintarSucursal() {
        val id = idSede()
        val nombre = sedes.find { it.optInt("id_sucursal") == id }?.texto("nombre")
        sede.text = "Sucursal: " + (nombre ?: id?.toString() ?: "Sin sucursal asignada")
    }
    private fun agregar() {
        val p = productos.getOrNull(producto.selectedItemPosition)
        require(p != null) { "Selecciona un producto." }
        val unidades = cantidad.text.toString().toIntOrNull()
        require(unidades != null && unidades > 0) { "Escribe una cantidad mayor que cero." }
        val id = p.getInt("id_producto")
        val anterior = detalle[id]
        val suma = (anterior?.cantidad ?: 0).toLong() + unidades
        require(suma <= Int.MAX_VALUE) { "Cantidad demasiado grande." }
        val precioAnterior = venta?.optJSONArray("detalles")?.filas()?.find { it.optInt("id_producto") == id }?.texto("precio_unitario")
        if (anterior == null) detalle[id] = Linea(id,p.getString("nombre"),unidades,(precioAnterior ?: p.getString("precio_venta")).toBigDecimal())
        else anterior.cantidad = suma.toInt()
        cantidad.setText("1"); pintar()
    }
    private fun pintar() {
        encabezado.text = venta?.let { "Editando venta #${it.getInt("id_venta")}" } ?: "Nueva venta"
        lineas.removeAllViews()
        if(detalle.isEmpty()) lineas.addView(TextView(this).apply {
            text="Agrega productos para ver el detalle de tu venta."
            textSize=14f; setPadding(0,dp(16),0,dp(8))
            setTextColor(Diseno.color(this@VentasActivity,R.color.ng_muted))
        })
        var suma = BigDecimal.ZERO
        for (linea in detalle.values) {
            val subtotal = linea.precio.multiply(linea.cantidad.toBigDecimal())
            suma += subtotal
            lineas.addView(filaResultado().apply {
                isAllCaps = false
                text = "${linea.nombre} · ${linea.cantidad} × Q${linea.precio} = Q${subtotal.setScale(2)}\nQuitar producto"
                setOnClickListener { confirmar("¿Quitar ${linea.nombre} del detalle?") { detalle.remove(linea.id); pintar() } }
            })
        }
        total.text = "Total: Q${suma.setScale(2)}"
        guardar.isEnabled = venta == null && detalle.isNotEmpty()
        editar.isEnabled = venta != null && detalle.isNotEmpty()
        borrar.isEnabled = venta != null
    }
    private fun nueva() {
        venta = null; detalle.clear(); sedeOriginal = null
        cantidad.setText("1"); pago.setSelection(0); estado.setSelection(0)
        pintarSucursal(); pintar(); arriba()
    }
    private fun enviar(modificar: Boolean) {
        val c = clientes.getOrNull(cliente.selectedItemPosition)
        val v = vendedores.getOrNull(vendedor.selectedItemPosition)
        val sucursal = idSede()
        require(c != null && v != null && sucursal != null) { "Selecciona un cliente y un vendedor con sucursal." }
        require(detalle.isNotEmpty()) { "Agrega al menos un producto." }
        val items = JSONArray()
        detalle.values.forEach { items.put(JSONObject().put("id_producto",it.id).put("cantidad",it.cantidad)) }
        val body = JSONObject().put("id_cliente",c.getInt("id_cliente")).put("id_vendedor",v.getInt("id_usuario"))
            .put("id_sucursal",sucursal).put("id_cajero",requireNotNull(Sesion.usuario).getInt("id_usuario"))
            .put("metodo_pago",pago.selectedItem.toString()).put("estado",estado.selectedItem.toString()).put("detalles",items)
        val ruta = if (modificar) {
            val original = requireNotNull(venta)
            body.put("version",original.getInt("version")); "ventas/${original.getInt("id_venta")}"
        } else "ventas"
        tarea({ api.solicitar(if (modificar) "PUT" else "POST",ruta,body) }) {
            Toast.makeText(this,if (modificar) "Venta actualizada." else "Venta registrada.",Toast.LENGTH_SHORT).show()
            nueva(); clientes = emptyList(); vendedores = emptyList(); productos = emptyList(); sedes = emptyList(); llenarSelectores(); pintarSucursal()
        }
    }
    private fun abrir(id: Int) {
        tarea({ api.solicitar("GET","ventas/$id").getJSONObject("data") }) { fila ->
            val items = fila.getJSONArray("detalles").filas().map {
                Linea(it.getInt("id_producto"),it.texto("producto_nombre"),it.getInt("cantidad"),it.getString("precio_unitario").toBigDecimal())
            }
            venta = fila; sedeOriginal = fila.getInt("id_sucursal")
            elegir(cliente,clientes,"id_cliente",fila.getInt("id_cliente"))
            elegir(vendedor,vendedores,"id_usuario",fila.getInt("id_vendedor"))
            pago.setSelection((0 until pago.count).indexOfFirst { pago.getItemAtPosition(it) == fila.texto("metodo_pago") })
            estado.setSelection((0 until estado.count).indexOfFirst { estado.getItemAtPosition(it) == fila.texto("estado") })
            detalle.clear(); items.forEach { detalle[it.id] = it }
            cantidad.setText("1"); pintarSucursal(); pintar(); arriba()
        }
    }
}
