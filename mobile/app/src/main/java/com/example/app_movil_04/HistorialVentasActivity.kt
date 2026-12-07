package com.example.app_movil_04

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.switchMap
import java.util.concurrent.Future
import androidx.lifecycle.ViewModelProvider
import com.example.app_movil_04.servicios.ApiClient
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import org.json.JSONObject
import java.text.Normalizer
import java.util.concurrent.Executors

class HistorialModelo : ViewModel() {
    data class Estado(
        val ventas: List<JSONObject> = emptyList(),
        val ocupado: Boolean = false,
        val eliminando: Boolean = false,
        val error: String? = null,
        val borradaDelFormulario: Int = -1
    )
    private val api = ApiClient(Conexion.URL_BASE)
    private val ejecutor = Executors.newSingleThreadExecutor()
    private val cambios = MutableLiveData(Estado())
    val estado: LiveData<Estado> = cambios
    var consulta = ""
    data class Detalle(val id: Int, val venta: JSONObject? = null, val error: String? = null)
    private val abierta = MutableLiveData<Int?>(null)
    val seleccion: Int? get() = abierta.value
    private val lector = Executors.newFixedThreadPool(2)
    private var lectura: Future<*>? = null

    // Cada selección tiene su propio resultado. Una respuesta anterior no puede pintar otra fila.
    val detalle: LiveData<Detalle?> = abierta.switchMap { id ->
        lectura?.cancel(true)
        val respuesta = MutableLiveData<Detalle?>(id?.let { Detalle(it) })
        if (id != null) {
            lectura = lector.submit {
                val resultado = runCatching {
                    val venta = api.solicitar("GET", "ventas/$id").getJSONObject("data")
                    require(venta.getInt("id_venta") == id)
                    venta.getJSONArray("detalles")
                    Detalle(id, venta)
                }.getOrElse { Detalle(id, error = "No se pudo cargar el detalle. Cierra la tarjeta y vuelve a abrirla.") }
                respuesta.postValue(resultado)
            }
        }
        respuesta
    }
    fun seleccionar(id: Int?) {
        if (abierta.value != id) abierta.value = id
    }

    init { cargar() }

    private fun ejecutar(eliminando: Boolean = false, operacion: (Estado) -> Estado) {
        val anterior = cambios.value ?: return
        if (anterior.ocupado) return
        cambios.value = anterior.copy(ocupado = true, eliminando = eliminando, error = null)
        ejecutor.execute {
            val resultado = runCatching { operacion(anterior).copy(ocupado = false, error = null) }
                .getOrElse { anterior.copy(ocupado = false, error = it.message ?: "No se pudo completar la operación.") }
            cambios.postValue(resultado)
        }
    }
    fun cargar() = ejecutar { previo ->
        previo.copy(ventas = api.solicitar("GET", "ventas").getJSONArray("data").filas())
    }
    fun eliminar(id: Int, version: Int, enFormulario: Int) = ejecutar(eliminando = true) { previo ->
        require(version >= 0) { "Falta la versión de esta venta. Actualiza el historial antes de eliminarla." }
        api.solicitar("DELETE", "ventas/$id?version=$version")
        previo.copy(ventas = previo.ventas.filterNot { it.getInt("id_venta") == id },
            borradaDelFormulario = if (id == enFormulario) id else previo.borradaDelFormulario)
    }
    override fun onCleared() { ejecutor.shutdown(); lector.shutdownNow(); super.onCleared() }
}

class HistorialVentasActivity : AppCompatActivity() {
    companion object {
        const val EDITAR = "editar_venta"
        const val BORRADA = "venta_borrada"
        const val EN_FORMULARIO = "venta_en_formulario"
    }
    private val modelo by lazy { ViewModelProvider(this)[HistorialModelo::class.java] }
    private lateinit var resumen: TextView
    private lateinit var acciones: LinearLayout
    private lateinit var seleccionada: TextView
    private lateinit var recargar: MaterialButton
    private lateinit var progreso: ProgressBar
    private lateinit var lista: ListView
    private lateinit var adaptador: BaseAdapter
    private var visibles = emptyList<JSONObject>()
    private fun dp(n: Int) = Diseno.dp(this,n)
    private fun texto(t: String, sp: Float, tono: Int = R.color.ng_text, negrita: Boolean = false) =
        TextView(this).apply {
            text = t; textSize = sp; setTextColor(Diseno.color(this@HistorialVentasActivity,tono))
            if (negrita) setTypeface(null,Typeface.BOLD)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!Sesion.verificar(this)) return
        val marco = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        setContentView(marco)
        ViewCompat.setOnApplyWindowInsetsListener(marco) { v, i ->
            val b = i.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(b.left,b.top,b.right,b.bottom); i
        }
        fun regresar() {
            if (modelo.estado.value?.eliminando == true) {
                Toast.makeText(this,"Espera a que termine la eliminación.",Toast.LENGTH_SHORT).show()
            } else finish()
        }
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() = regresar()
        })
        marco.addView(Diseno.cabecera(this,"Volver a ventas",true,"Volver a ventas",::regresar))
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18),dp(6),dp(18),dp(10))
            isFocusableInTouchMode = true
        }
        marco.addView(panel,LinearLayout.LayoutParams(-1,0,1f))
        panel.addView(texto("Historial de ventas",26f,negrita=true))
        val caja = TextInputLayout(this).apply {
            hint = "ID, cliente, vendedor o fecha"
            startIconDrawable = Diseno.icono(this@HistorialVentasActivity,R.drawable.ic_search)
            endIconMode = TextInputLayout.END_ICON_CLEAR_TEXT
        }
        val buscar = TextInputEditText(caja.context).apply {
            setSingleLine(); imeOptions=android.view.inputmethod.EditorInfo.IME_ACTION_DONE
            setText(modelo.consulta); setSelection(length())
        }
        caja.addView(buscar)
        panel.addView(caja,LinearLayout.LayoutParams(-1,-2).apply { topMargin=dp(12) })
        val estadoFila = LinearLayout(this).apply { gravity=Gravity.CENTER_VERTICAL }
        resumen=texto("",14f,R.color.ng_muted)
        resumen.accessibilityLiveRegion=View.ACCESSIBILITY_LIVE_REGION_POLITE
        estadoFila.addView(resumen,LinearLayout.LayoutParams(0,-2,1f))
        recargar=MaterialButton(this).apply {
            text="Recargar"
            Diseno.boton(this,"Recargar")
            setIconResource(R.drawable.ic_recargar)
            contentDescription="Recargar historial de ventas"
            setOnClickListener { modelo.seleccionar(null); modelo.cargar() }
        }
        estadoFila.addView(recargar)
        panel.addView(estadoFila)
        progreso=ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal).apply { isIndeterminate=true }
        panel.addView(progreso,LinearLayout.LayoutParams(-1,dp(3)))
        lista=ListView(this).apply { divider=null; dividerHeight=dp(8); id=View.generateViewId() }
        panel.addView(lista,LinearLayout.LayoutParams(-1,0,1f))
        adaptador=object:BaseAdapter() {
            override fun getCount()=visibles.size
            override fun getItem(position:Int)=visibles[position]
            override fun getItemId(position:Int)=getItem(position).getLong("id_venta")
            override fun hasStableIds()=true
            override fun getView(position:Int,convertView:View?,parent:ViewGroup):View {
                val fila=convertView as? FilaVenta ?: FilaVenta()
                fila.mostrar(getItem(position))
                return fila
            }
        }
        lista.adapter=adaptador
        lista.setOnItemClickListener { _,_,pos,_ ->
            val id=visibles[pos].getInt("id_venta")
            modelo.seleccionar(if(modelo.seleccion==id) null else id)
            pintar()
        }
        acciones=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(0,dp(10),0,0) }
        seleccionada=texto("",14f,negrita=true)
        acciones.addView(seleccionada)
        val botones=LinearLayout(this)
        fun accion(t:String, f:()->Unit):MaterialButton = MaterialButton(this).apply {
            text=t; Diseno.boton(this,t); setOnClickListener { f() }
        }
        botones.addView(accion("Editar") {
            val venta=actual() ?: return@accion
            devolver(venta.getInt("id_venta")); finish()
        },LinearLayout.LayoutParams(0,-2,1f).apply { marginEnd=dp(8) })
        botones.addView(accion("Eliminar") {
            val venta=actual() ?: return@accion
            val id=venta.getInt("id_venta")
            AlertDialog.Builder(this).setTitle("¿Eliminar la venta #$id?")
                .setMessage("${venta.texto("cliente_nombre")} · ${importe(venta)}")
                .setNegativeButton("Cancelar",null)
                .setPositiveButton("Eliminar") { _,_ ->
                    modelo.eliminar(id,venta.optInt("version",-1),intent.getIntExtra(EN_FORMULARIO,-1))
                }.show()
        },LinearLayout.LayoutParams(0,-2,1f))
        acciones.addView(botones); panel.addView(acciones)
        buscar.doAfterTextChanged { modelo.consulta=it.toString(); pintar() }
        modelo.detalle.observe(this) { adaptador.notifyDataSetChanged() }
        modelo.estado.observe(this) {
            if (it.borradaDelFormulario>0) devolver()
            pintar()
        }
    }
    private fun devolver(editar:Int = -1) {
        setResult(Activity.RESULT_OK, Intent().putExtra(EDITAR,editar)
            .putExtra(BORRADA,modelo.estado.value?.borradaDelFormulario ?: -1))
    }
    private fun actual(): JSONObject? {
        val fila = visibles.find { it.optInt("id_venta") == modelo.seleccion } ?: return null
        return modelo.detalle.value?.takeIf { it.id == modelo.seleccion }?.venta ?: fila
    }
    private fun normalizar(texto:String)=Normalizer.normalize(texto,Normalizer.Form.NFD)
        .replace(Regex("\\p{M}+"),"").lowercase()
    private fun fecha(v:JSONObject)=listOf("fecha_hora","fecha","fecha_venta").firstNotNullOfOrNull {
        v.texto(it).takeIf(String::isNotBlank)
    }.orEmpty().substringBefore('T').substringBefore(' ')
    private fun importe(v:JSONObject)="Q"+(v.texto("total").toBigDecimalOrNull()?.setScale(2,java.math.RoundingMode.HALF_UP)?.toPlainString() ?: "—")
    private fun pintar() {
        val e=modelo.estado.value ?: return
        val q=normalizar(modelo.consulta.trim())
        visibles=e.ventas.filter { v ->
            when {
                q.isBlank() -> true
                q.removePrefix("#").all(Char::isDigit) -> v.texto("id_venta")==q.removePrefix("#")
                else -> listOf(v.texto("cliente_nombre"),v.texto("vendedor_nombre"),v.texto("sucursal_nombre"),
                    v.texto("estado"),v.texto("metodo_pago"),fecha(v)).any { q in normalizar(it) }
            }
        }
        val actual=actual()
        if(actual==null) modelo.seleccionar(null)
        resumen.text=when {
            e.ocupado -> "Procesando…"
            e.error!=null -> e.error
            visibles.isEmpty() && q.isNotEmpty() -> "Ninguna venta coincide con tu búsqueda."
            visibles.isEmpty() -> "Aún no hay ventas registradas."
            visibles.size==1 -> "1 venta"
            else -> "${visibles.size} ventas"
        }
        progreso.visibility=if(e.ocupado) View.VISIBLE else View.GONE
        lista.isEnabled=!e.ocupado; recargar.isEnabled=!e.ocupado
        seleccionada.text=actual?.let { "Venta #${it.getInt("id_venta")} seleccionada" }
        acciones.visibility=if(actual!=null && !e.ocupado) View.VISIBLE else View.GONE
        adaptador.notifyDataSetChanged()
    }
    private fun moneda(valor: String): String = valor.toBigDecimalOrNull()
        ?.setScale(2, java.math.RoundingMode.HALF_UP)?.let { "Q"+it.toPlainString() } ?: "—"

    private inner class FilaVenta: LinearLayout(this@HistorialVentasActivity) {
        val cliente=texto("",17f,negrita=true)
        val total=texto("",16f,R.color.ng_primary,true)
        val info=texto("",14f,R.color.ng_muted)
        val flecha=Diseno.imagen(this@HistorialVentasActivity,R.drawable.ic_chevron,18)
        val cuerpo=LinearLayout(context).apply { orientation=VERTICAL }
        private var ultimoDetalle: HistorialModelo.Detalle? = null
        private var ultimoId = -1
        init {
            orientation=VERTICAL; setPadding(dp(16),dp(12),dp(16),dp(12))
            val linea=LinearLayout(context).apply { gravity=Gravity.CENTER_VERTICAL }
            linea.addView(cliente,LayoutParams(0,-2,1f).apply { marginEnd=dp(8) })
            linea.addView(total)
            linea.addView(flecha,LayoutParams(dp(18),dp(18)).apply { marginStart=dp(8) })
            addView(linea)
            info.setPadding(0,dp(5),0,0); addView(info); addView(cuerpo)
        }
        fun mostrar(v:JSONObject) {
            val id=v.getInt("id_venta"); val elegida=id==modelo.seleccion
            background=Diseno.fondo(context,if(elegida) R.color.ng_soft else R.color.ng_surface,true)
            val detalle = modelo.detalle.value?.takeIf { elegida && it.id == id }
            val encabezado = detalle?.venta ?: v
            cliente.text=encabezado.texto("cliente_nombre").ifBlank { "Cliente" }
            total.text=importe(encabezado)
            info.text=listOf("#$id",fecha(encabezado),encabezado.texto("estado").lowercase().replaceFirstChar(Char::uppercase))
                .filter(String::isNotBlank).joinToString("  ·  ")
            flecha.rotation = if (elegida) -90f else 90f
            cuerpo.visibility = if (elegida) View.VISIBLE else View.GONE
            if (ultimoId != id || ultimoDetalle !== detalle || (elegida && cuerpo.childCount == 0)) {
                cuerpo.removeAllViews()
                if (elegida) mostrarDetalle(detalle)
                ultimoId = id
                ultimoDetalle = detalle
            }
            isSelected=elegida
        }

        private fun mostrarDetalle(detalle: HistorialModelo.Detalle?) {
            cuerpo.addView(View(context).apply { setBackgroundColor(Diseno.color(context,R.color.ng_line)) },
                LayoutParams(-1,dp(1)).apply { topMargin=dp(12); bottomMargin=dp(8) })
            val datos=detalle?.venta
            if (datos==null) {
                cuerpo.addView(texto(detalle?.error ?: "Cargando detalle…",14f,R.color.ng_muted))
                return
            }
            fun dato(etiqueta:String, clave:String) {
                val valor=datos.texto(clave).ifBlank { "Sin registrar" }
                cuerpo.addView(texto("$etiqueta: $valor",15f).apply { setPadding(0,dp(3),0,dp(3)) })
            }
            dato("Vendedor","vendedor_nombre")
            dato("Sucursal","sucursal_nombre")
            dato("Método de pago","metodo_pago")
            val productos=datos.getJSONArray("detalles")
            cuerpo.addView(texto("Productos",16f,negrita=true).apply { setPadding(0,dp(12),0,dp(3)) })
            if(productos.length()==0) cuerpo.addView(texto("Sin productos registrados",14f,R.color.ng_muted))
            for (i in 0 until productos.length()) {
                val producto=productos.getJSONObject(i)
                val fila=LinearLayout(context).apply { gravity=Gravity.CENTER_VERTICAL }
                val nombre=producto.texto("producto_nombre").ifBlank { "Producto #"+producto.texto("id_producto") }
                fila.addView(texto(nombre,15f,negrita=true),LayoutParams(0,-2,1f).apply { marginEnd=dp(8) })
                fila.addView(texto(moneda(producto.texto("subtotal")),15f,R.color.ng_primary,true))
                cuerpo.addView(fila, LayoutParams(-1,-2).apply { topMargin=dp(7) })
                cuerpo.addView(texto(producto.texto("cantidad")+" × "+moneda(producto.texto("precio_unitario")),14f,R.color.ng_muted))
            }
        }
    }
}
