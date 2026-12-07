package com.example.app_movil_04

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.text.InputType
import android.widget.CheckBox
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatDelegate
import org.json.JSONObject

class MainActivity : Pantalla() {
    override val requiereSesion = false
    private var continuar: (() -> Unit)? = null
    private val permiso = registerForActivityResult(ActivityResultContracts.RequestPermission()) { permitido ->
        if (permitido) continuar?.invoke() else error(Exception("Permite la conexión con tu red local para iniciar sesión."))
        continuar = null
    }
    override fun construir() {
        titulo("Bienvenido")
        tarjeta("Iniciar sesión")
        val usuario = campo("Usuario")
        val clave = campo("Contraseña", InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD)
        clave.transformationMethod = OcultarClave
        contenido.addView(CheckBox(this).apply {
            text = "Mostrar contraseña"
            isChecked = false
            setOnCheckedChangeListener { _, mostrar ->
                val cursor = clave.selectionEnd.coerceIn(0, clave.length())
                clave.transformationMethod = if (mostrar) null else OcultarClave
                clave.setSelection(cursor)
            }
        })
        boton("Iniciar sesión") {
            val nombre = usuario.text.toString().trim()
            val secreta = clave.text.toString()
            require(nombre.isNotEmpty() && secreta.isNotEmpty()) { "Escribe tu usuario y contraseña." }
            val ingresar = {
                tarea({
                    val datos = api.solicitar("POST","login",JSONObject().put("usuario",nombre).put("clave",secreta)).getJSONObject("data")
                    require(datos.getInt("id_usuario") > 0) { "Respuesta de usuario inválida." }
                    datos
                }) { datos ->
                    Sesion.usuario = datos
                    clave.text.clear()
                    startActivity(Intent(this, MenuActivity::class.java)); finish()
                }
            }
            if (Build.VERSION.SDK_INT >= 37 && checkSelfPermission("android.permission.ACCESS_LOCAL_NETWORK") != PackageManager.PERMISSION_GRANTED) {
                continuar = ingresar; permiso.launch("android.permission.ACCESS_LOCAL_NETWORK")
            } else ingresar()
        }

    }
}

