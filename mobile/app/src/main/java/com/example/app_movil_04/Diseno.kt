package com.example.app_movil_04

import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

/** Componentes visuales compartidos. No realiza consultas ni modifica formularios. */
object Diseno {
    fun dp(c: Context, n: Int) = (n * c.resources.displayMetrics.density).toInt()
    fun color(c: Context, id: Int) = ContextCompat.getColor(c, id)
    fun fondo(c: Context, relleno: Int, borde: Boolean = false) = GradientDrawable().apply {
        cornerRadius = dp(c,12).toFloat(); setColor(color(c,relleno))
        if (borde) setStroke(dp(c,1),color(c,R.color.ng_line))
    }
    fun icono(c: Context, recurso: Int, tinta: Int = R.color.ng_primary) =
        ContextCompat.getDrawable(c,recurso)!!.mutate().apply { setTint(color(c,tinta)) }
    fun imagen(c: Context, recurso: Int, tamano: Int = 24) = ImageView(c).apply {
        setImageDrawable(icono(c,recurso)); importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
        layoutParams = LinearLayout.LayoutParams(dp(c,tamano),dp(c,tamano))
    }
    fun cabecera(a: AppCompatActivity, texto: String, volver: Boolean, destino: String = "Volver al menú", regresar: () -> Unit = { a.finish() }): LinearLayout = LinearLayout(a).apply {
        orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL
        setPadding(dp(a,12),dp(a,6),dp(a,12),dp(a,6)); setBackgroundColor(color(a,R.color.ng_bg))
        if (volver) addView(accionIcono(a,R.drawable.ic_back,destino,regresar))
        else addView(imagen(a,R.drawable.ic_box,28).apply {
            setImageResource(R.mipmap.ic_launcher)
            layoutParams = LinearLayout.LayoutParams(dp(a,32),dp(a,32)).apply { marginStart=dp(a,8); marginEnd=dp(a,12) }
        })
        addView(TextView(a).apply {
            text=texto; textSize=18f; setTextColor(color(a,R.color.ng_text)); setTypeface(null,Typeface.BOLD)
            layoutParams=LinearLayout.LayoutParams(0,-2,1f)
        })
        val oscuro = a.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
        addView(accionIcono(a,if(oscuro) R.drawable.ic_moon else R.drawable.ic_sun,
            if(oscuro) "Modo oscuro. Cambiar a modo claro" else "Modo claro. Cambiar a modo oscuro") { alternarTema(a) })
    }
    fun accionIcono(c: Context, recurso: Int, descripcion: String, accion: () -> Unit) =
        MaterialButton(c).apply {
            backgroundTintList=ColorStateList.valueOf(color(c,R.color.ng_soft))
            text=""; icon=icono(c,recurso); iconTint=ColorStateList.valueOf(color(c,R.color.ng_primary))
            iconSize=dp(c,22); iconPadding=0; cornerRadius=dp(c,14)
            setPadding(dp(c,12),0,dp(c,12),0); minWidth=0; minimumWidth=0
            contentDescription=descripcion
            if(android.os.Build.VERSION.SDK_INT>=26) tooltipText=descripcion
            layoutParams=LinearLayout.LayoutParams(dp(c,48),dp(c,48))
            setOnClickListener { accion() }
        }
    fun iconoAccion(t: String): Int = when {
        t.startsWith("Eliminar") || t.startsWith("Quitar") -> R.drawable.ic_delete
        t.startsWith("Actualizar") || t == "Editar" -> R.drawable.ic_edit
        t.startsWith("Guardar") || t.startsWith("Registrar") -> R.drawable.ic_check
        t.startsWith("Buscar") -> R.drawable.ic_search
        t.startsWith("Listar") || t.startsWith("Cargar") || t.startsWith("Historial") -> R.drawable.ic_list
        t.startsWith("Cerrar") -> R.drawable.ic_logout
        t.startsWith("Iniciar") -> R.drawable.ic_lock
        else -> R.drawable.ic_plus
    }
    fun boton(b: MaterialButton, texto: String = b.text.toString()) {
        val c=b.context
        b.isAllCaps=false; b.cornerRadius=dp(c,12); b.textSize=14f
        b.minHeight=dp(c,52); b.minimumHeight=dp(c,52)
        b.icon=icono(c,iconoAccion(texto)); b.iconSize=dp(c,18); b.iconPadding=dp(c,6)
        val principal=texto.startsWith("Guardar") || texto.startsWith("Registrar") || texto.startsWith("Iniciar") || texto.startsWith("Agregar")
        val peligro=texto.startsWith("Eliminar") || texto.startsWith("Cerrar")
        val tinta=if(principal) R.color.ng_onprimary else if(peligro) R.color.ng_danger else R.color.ng_primary
        fun estados(activo:Int, inactivo:Int)=ColorStateList(arrayOf(intArrayOf(android.R.attr.state_enabled),intArrayOf()),intArrayOf(color(c,activo),color(c,inactivo)))
        b.backgroundTintList=estados(if(principal) R.color.ng_primary else R.color.ng_soft,R.color.ng_input)
        b.setTextColor(estados(tinta,R.color.ng_muted)); b.iconTint=estados(tinta,R.color.ng_muted)
        b.strokeWidth=if(peligro) dp(c,1) else 0
        b.strokeColor=estados(R.color.ng_danger,R.color.ng_line)
    }
    fun selector(s: Spinner) {
        val c=s.context
        // Conserva la flecha del selector del sistema; el contenedor aporta el fondo.
        s.minimumHeight=dp(c,52)
        s.setPadding(dp(c,8),dp(c,4),dp(c,8),dp(c,4))
    }
    fun decorar(v: View) {
        val c=v.context
        when(v) {
            is MaterialButton -> boton(v)
            is MaterialCardView -> { v.radius=dp(c,20).toFloat(); v.cardElevation=0f; v.setCardBackgroundColor(color(c,R.color.ng_surface)); v.strokeColor=color(c,R.color.ng_line); v.strokeWidth=dp(c,1) }
            is Spinner -> selector(v)
            is EditText -> { v.textSize=16f; v.setTextColor(color(c,R.color.ng_text)); v.setHintTextColor(color(c,R.color.ng_muted)); v.minimumHeight=dp(c,52) }
        }
        if(v is LinearLayout && v.orientation==LinearLayout.HORIZONTAL && v.childCount==2 &&
            v.getChildAt(0) is MaterialButton && v.getChildAt(1) is MaterialButton &&
            (c.resources.configuration.screenWidthDp<360 || c.resources.configuration.fontScale>1.2f)) {
            v.orientation=LinearLayout.VERTICAL
            for(i in 0 until v.childCount) v.getChildAt(i).layoutParams=LinearLayout.LayoutParams(-1,-2)
        }
        if(v is ViewGroup) for(i in 0 until v.childCount) decorar(v.getChildAt(i))
    }
}
