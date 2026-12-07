package com.example.app_movil_04

import com.google.android.material.card.MaterialCardView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputLayout
import com.google.android.material.textfield.TextInputEditText
import android.graphics.Typeface
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.app_movil_04.servicios.ApiClient
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.Executors

object Sesion {
    var usuario: JSONObject? = null
    fun verificar(pantalla: AppCompatActivity): Boolean {
        if (usuario != null) return true
        salir(pantalla)
        return false
    }
    fun salir(pantalla: AppCompatActivity) {
        usuario = null
        pantalla.startActivity(Intent(pantalla, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK))
        pantalla.finish()
    }
}

fun JSONArray.filas() = List(length()) { getJSONObject(it) }
fun JSONObject.texto(clave: String) = if (isNull(clave)) "" else optString(clave)

class MemoriaFormulario : androidx.lifecycle.ViewModel() {
    var borrador: Any? = null
}

abstract class Pantalla : AppCompatActivity() {
    private val memoria by lazy { androidx.lifecycle.ViewModelProvider(this)[MemoriaFormulario::class.java] }
    protected fun recuperarBorrador(): Any? = memoria.borrador.also { memoria.borrador = null }
    protected open fun capturarBorrador(): Any? = null

    protected open val requiereSesion = true
    protected val api = ApiClient(Conexion.URL_BASE)
    private lateinit var raiz: LinearLayout
    protected lateinit var contenido: LinearLayout
    protected lateinit var scroll: ScrollView
    private lateinit var aviso: TextView
    private val ejecutor = Executors.newSingleThreadExecutor()
    private var trabajando = false
    protected abstract fun construir()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (requiereSesion && !Sesion.verificar(this)) return
        raiz = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(8), dp(20), dp(28))
        }
        contenido = raiz
        scroll = ScrollView(this).also { it.isFillViewport = true; it.addView(raiz) }
        val marco = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        marco.addView(Diseno.cabecera(this,"NexoGest",requiereSesion && this !is MenuActivity))
        marco.addView(scroll,LinearLayout.LayoutParams(-1,0,1f))
        setContentView(marco)
        ViewCompat.setOnApplyWindowInsetsListener(marco) { v, i ->
            val borde = i.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(borde.left, borde.top, borde.right, borde.bottom)
            i
        }
        aviso = TextView(this).apply { accessibilityLiveRegion = View.ACCESSIBILITY_LIVE_REGION_POLITE }
        construir()
        raiz.addView(aviso, 0)
        aviso.visibility = View.GONE
    }
    protected fun dp(valor: Int) = (valor * resources.displayMetrics.density).toInt()
    protected fun titulo(texto: String) = etiqueta(texto, 28f).also {
        it.setTypeface(it.typeface, Typeface.BOLD)
    }
    protected fun tarjeta(titulo: String) {
        val tarjeta = MaterialCardView(this).apply {
            radius = dp(20).toFloat()
            setCardBackgroundColor(Diseno.color(this@Pantalla,R.color.ng_surface))
            strokeColor = Diseno.color(this@Pantalla,R.color.ng_line)
            cardElevation = 0f
            strokeWidth = dp(1)
        }
        val grupo = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(16), dp(18), dp(18))
        }
        tarjeta.addView(grupo)
        raiz.addView(tarjeta, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(16) })
        contenido = grupo
        etiqueta(titulo, 18f).setTypeface(null, Typeface.BOLD)
    }
    protected fun pareja(primero: Button, segundo: Button) {
        val padre = primero.parent as LinearLayout
        padre.removeView(primero)
        padre.removeView(segundo)
        val compacto = resources.configuration.screenWidthDp < 360 || resources.configuration.fontScale > 1.2f ||
            maxOf(primero.text.length,segundo.text.length)>14
        val fila = LinearLayout(this).apply { orientation=if(compacto) LinearLayout.VERTICAL else LinearLayout.HORIZONTAL }
        padre.addView(fila)
        if(compacto) {
            fila.addView(primero,LinearLayout.LayoutParams(-1,-2))
            fila.addView(segundo,LinearLayout.LayoutParams(-1,-2))
        } else {
            fila.addView(primero, LinearLayout.LayoutParams(0,-2,1f).apply { marginEnd = dp(8) })
            fila.addView(segundo, LinearLayout.LayoutParams(0,-2,1f))
        }
    }
    protected fun filaResultado() = MaterialButton(this, null,
        com.google.android.material.R.attr.materialButtonOutlinedStyle).apply {
            isAllCaps = false; cornerRadius=dp(12); textSize=14f
            gravity=android.view.Gravity.START or android.view.Gravity.CENTER_VERTICAL
            setPadding(dp(14),dp(12),dp(14),dp(12)); minHeight=dp(64)
            strokeColor=android.content.res.ColorStateList.valueOf(Diseno.color(this@Pantalla,R.color.ng_line))
            setTextColor(Diseno.color(this@Pantalla,R.color.ng_text))
            layoutParams=LinearLayout.LayoutParams(-1,-2).apply { topMargin=dp(8) }
        }

    protected fun etiqueta(texto: String, size: Float = 16f): TextView =
        TextView(this).apply {
            text = texto; textSize = size; setTextColor(Diseno.color(this@Pantalla, if(size>=18f) R.color.ng_text else R.color.ng_muted)); setPadding(0,dp(8),0,dp(4))
            contenido.addView(this)
        }
    protected fun campo(nombre: String, tipo: Int = InputType.TYPE_CLASS_TEXT): EditText {
        val envoltura = TextInputLayout(this).apply {
            hint = nombre.substringBefore(" (al editar")
            if(nombre.contains("al editar")) helperText="Al editar, deja vacía para conservarla"
            boxBackgroundMode = TextInputLayout.BOX_BACKGROUND_OUTLINE
            val simbolo = when {
                nombre == "Usuario" -> R.drawable.ic_person
                nombre.startsWith("Contraseña") -> R.drawable.ic_lock
                nombre.startsWith("Buscar") -> R.drawable.ic_search
                nombre.startsWith("Correo") -> R.drawable.ic_mail
                nombre == "Teléfono" -> R.drawable.ic_phone
                else -> null
            }
            simbolo?.let { startIconDrawable=Diseno.icono(this@Pantalla,it) }
        }
        val entrada = TextInputEditText(envoltura.context).apply {
            textSize=16f
            inputType = tipo
            setSingleLine()
            if ((tipo and InputType.TYPE_MASK_VARIATION) == InputType.TYPE_TEXT_VARIATION_PASSWORD) transformationMethod = OcultarClave
        }
        envoltura.addView(entrada)
        contenido.addView(envoltura, LinearLayout.LayoutParams(-1,-2).apply { topMargin = dp(8); bottomMargin = dp(2) })
        return entrada
    }
    protected fun selector(nombre: String): Spinner {
        val label = etiqueta(nombre)
        return Spinner(this).also {
            it.id = View.generateViewId(); label.labelFor = it.id
            Diseno.selector(it)
            val marco = FrameLayout(this).apply { background=Diseno.fondo(this@Pantalla,R.color.ng_input,true) }
            marco.addView(it,FrameLayout.LayoutParams(-1,-2))
            contenido.addView(marco,LinearLayout.LayoutParams(-1,-2).apply { topMargin=dp(4); bottomMargin=dp(8) })
        }
    }
    protected fun opciones(s: Spinner, nombres: List<String>) {
        s.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, nombres)
    }
    protected fun boton(nombre: String, accion: () -> Unit): Button =
        MaterialButton(this).apply {
            text = nombre; isAllCaps = false
            Diseno.boton(this,nombre)
            setOnClickListener { if (!trabajando) try { accion() } catch(e: Exception) { error(e) } }
            contenido.addView(this,LinearLayout.LayoutParams(-1,-2).apply { topMargin=dp(4) })
        }
    protected fun error(e: Exception) {
        val texto = e.message ?: "No se pudo completar la operación."
        aviso.visibility = View.VISIBLE
        aviso.text = texto
        Toast.makeText(this, texto, Toast.LENGTH_LONG).show()
    }
    protected fun confirmar(texto: String, accion: () -> Unit) {
        AlertDialog.Builder(this).setMessage(texto).setNegativeButton("Cancelar", null)
            .setPositiveButton("Confirmar") { _, _ -> if (!trabajando) accion() }.show()
    }
    protected fun <T> tarea(operacion: () -> T, listo: (T) -> Unit) {
        if (trabajando) return
        trabajando = true
        aviso.visibility = View.VISIBLE
        aviso.text = "Consultando…"
        // Mantener estable la selección mientras llega la respuesta.
        window.setFlags(android.view.WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
            android.view.WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE)
        ejecutor.execute {
            val resultado = runCatching(operacion)
            runOnUiThread {
                if (!isDestroyed && !isFinishing) {
                    trabajando = false
                    window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE)
                    aviso.visibility = View.GONE
                    aviso.text = ""
                    resultado.fold({ valor -> try { listo(valor) } catch(e: Exception) { error(e) } },
                        { e -> error(Exception(e.message, e)) })
                }
            }
        }
    }
    protected fun lista(ruta: String) = api.solicitar("GET", ruta).getJSONArray("data").filas()
    protected fun arriba() { scroll.post { scroll.smoothScrollTo(0,0) } }
    override fun onDestroy() {
        if (isChangingConfigurations) memoria.borrador = capturarBorrador()
        ejecutor.shutdownNow()
        super.onDestroy()
    }
}
