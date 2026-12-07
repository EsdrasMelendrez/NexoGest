package com.example.app_movil_04

import android.content.Intent
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*
import com.google.android.material.card.MaterialCardView

class MenuActivity : Pantalla() {
    override fun construir() {
        titulo("Hola, " + Sesion.usuario!!.optString("nombre","" ).ifBlank { "bienvenido" })
        etiqueta("¿Qué quieres gestionar hoy?")
        val grid=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL }
        contenido.addView(grid,LinearLayout.LayoutParams(-1,-2).apply { topMargin=dp(20) })
        val modulos=listOf(
            Triple("Ventas","Registrar y consultar",R.drawable.ic_receipt),
            Triple("Clientes","Datos y contactos",R.drawable.ic_person),
            Triple("Productos","Precios y existencias",R.drawable.ic_box),
            Triple("Vendedores","Equipo de trabajo",R.drawable.ic_people),
            Triple("Sucursales","Ubicaciones",R.drawable.ic_store))
        // Tarjetas horizontales legibles incluso con fuentes grandes y pantallas estrechas.
        modulos.forEach { (nombre,detalle,icono) ->
            val card=MaterialCardView(this).apply {
                radius=dp(18).toFloat(); cardElevation=0f; strokeWidth=dp(1)
                strokeColor=Diseno.color(this@MenuActivity,R.color.ng_line)
                setCardBackgroundColor(Diseno.color(this@MenuActivity,R.color.ng_surface))
                isClickable=true; isFocusable=true
                contentDescription="$nombre. $detalle. Abrir"
                setOnClickListener {
                    val destino=when(nombre) { "Clientes" -> ClientesActivity::class.java; "Ventas" -> VentasActivity::class.java; else -> CatalogoActivity::class.java }
                    startActivity(Intent(this@MenuActivity,destino).putExtra("modulo",nombre))
                }
            }
            val fila=LinearLayout(this).apply {
                gravity=Gravity.CENTER_VERTICAL; minimumHeight=dp(88)
                setPadding(dp(16),dp(16),dp(16),dp(16))
                importantForAccessibility=android.view.View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS
            }
            fila.addView(Diseno.imagen(this,icono,48).apply { background=Diseno.fondo(this@MenuActivity,R.color.ng_soft); setPadding(dp(12),dp(12),dp(12),dp(12)) })
            val textos=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(dp(14),0,dp(6),0) }
            textos.addView(TextView(this).apply { text=nombre; textSize=18f; setTypeface(null,Typeface.BOLD); setTextColor(Diseno.color(this@MenuActivity,R.color.ng_text)) })
            textos.addView(TextView(this).apply { text=detalle; textSize=13f; setPadding(0,dp(4),0,0); setTextColor(Diseno.color(this@MenuActivity,R.color.ng_muted)) })
            fila.addView(textos,LinearLayout.LayoutParams(0,-2,1f))
            fila.addView(Diseno.imagen(this,R.drawable.ic_chevron,20))
            card.addView(fila)
            grid.addView(card,LinearLayout.LayoutParams(-1,-2).apply { bottomMargin=dp(12) })
        }
        boton("Cerrar sesión") { confirmar("¿Cerrar la sesión de NexoGest?") { Sesion.salir(this) } }
    }
}
