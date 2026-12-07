package com.example.app_movil_04

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.button.MaterialButton

class ClientesActivity : AppCompatActivity() {
    private lateinit var desplazamiento: ScrollView
    private lateinit var modelo: ClientesViewModel
    private lateinit var nombre: EditText
    private lateinit var nit: EditText
    private lateinit var telefono: EditText
    private lateinit var correo: EditText
    private lateinit var buscar: EditText
    private lateinit var criterio: Spinner
    private lateinit var resultado: TextView
    private lateinit var codigo: TextView
    private lateinit var resumen: TextView
    private lateinit var lista: LinearLayout
    private lateinit var progreso: ProgressBar
    private lateinit var guardar: Button
    private lateinit var actualizar: Button
    private lateinit var eliminar: Button
    private lateinit var botones: List<Button>
    private val permisoRed = registerForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.RequestPermission()
    ) { concedido ->
        Toast.makeText(this, if (concedido) "Permiso concedido. Vuelve a pulsar la operación."
            else "Permite el acceso a la red local para consultar los clientes.", Toast.LENGTH_LONG).show()
    }
    private var revisionPintada = -1
    private var filasPintadas: List<Cliente>? = null
    private var idPintado: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!Sesion.verificar(this)) return
        enableEdgeToEdge()
        val formulario = layoutInflater.inflate(R.layout.activity_main,null)
        val marco = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL }
        marco.addView(Diseno.cabecera(this,"NexoGest",true))
        marco.addView(formulario,LinearLayout.LayoutParams(-1,0,1f))
        setContentView(marco)
        Diseno.decorar(formulario)
        ViewCompat.setOnApplyWindowInsetsListener(marco) { vista, insets ->
            val margenes = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            vista.setPadding(margenes.left, margenes.top, margenes.right, margenes.bottom)
            insets
        }
        desplazamiento = findViewById(R.id.main)
        modelo = ViewModelProvider(this)[ClientesViewModel::class.java]
        nombre = findViewById(R.id.txtNombre)
        nit = findViewById(R.id.txtNit)
        telefono = findViewById(R.id.txtTelefono)
        correo = findViewById(R.id.txtCorreo)
        buscar = findViewById(R.id.txtBuscar)
        criterio = findViewById(R.id.cmbCriterio)
        resultado = findViewById(R.id.txtResultado)
        codigo = findViewById(R.id.txtCodigo)
        resumen = findViewById(R.id.txtResumen)
        lista = findViewById(R.id.listaClientes)
        progreso = findViewById(R.id.progreso)
        guardar = findViewById(R.id.btnGuardar)
        actualizar = findViewById(R.id.btnActualizar)
        eliminar = findViewById(R.id.btnEliminar)
        botones = listOf(guardar, actualizar, eliminar, findViewById(R.id.btnBuscar),
            findViewById(R.id.btnListar), findViewById(R.id.btnLimpiar))
        criterio.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item,
            listOf("ID exacto", "Nombre", "NIT exacto"))
        criterio.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                buscar.hint = when (position) {
                    0 -> "Escribe el ID exacto, por ejemplo: 3"
                    1 -> "Inicio del nombre, por ejemplo: Es"
                    else -> "Escribe el NIT completo"
                }
                val numerico = position == 0 || position == 2
                // Descarta la consulta anterior si no es válida para el nuevo criterio.
                if (numerico && buscar.text.any { it !in '0'..'9' }) {
                    buscar.text.clear()
                }
                if (numerico) {
                    buscar.inputType = android.text.InputType.TYPE_CLASS_NUMBER
                    buscar.keyListener = android.text.method.DigitsKeyListener.getInstance("0123456789")
                } else {
                    buscar.keyListener = android.text.method.TextKeyListener.getInstance()
                    buscar.inputType = android.text.InputType.TYPE_CLASS_TEXT
                }
                // Actualiza también un teclado que ya estuviera abierto.
                val teclado = getSystemService(android.content.Context.INPUT_METHOD_SERVICE)
                    as android.view.inputmethod.InputMethodManager
                teclado.restartInput(buscar)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }
        guardar.setOnClickListener { guardar(false) }
        actualizar.setOnClickListener { guardar(true) }
        eliminar.setOnClickListener { confirmarEliminar() }
        findViewById<Button>(R.id.btnLimpiar).setOnClickListener { modelo.nuevo() }
        findViewById<Button>(R.id.btnListar).setOnClickListener { conPermiso { modelo.listar() } }
        findViewById<Button>(R.id.btnBuscar).setOnClickListener { conPermiso { modelo.buscar(criterio.selectedItemPosition, buscar.text.toString()) } }
        buscar.setOnEditorActionListener { _, _, _ ->
            conPermiso { modelo.buscar(criterio.selectedItemPosition, buscar.text.toString()) }; true
        }
        // Android restaura los textos; no los sobrescribimos al rotar la pantalla.
        revisionPintada = savedInstanceState?.getInt("revision", -1) ?: -1
        modelo.estado.observe(this) { pintar(it) }
    }

    private fun pintar(estado: EstadoClientes) {
        codigo.text = estado.seleccionado?.let { "Cliente seleccionado · ID ${it.id}" } ?: "Nuevo cliente · ID automático"
        resultado.text = estado.mensaje
        progreso.visibility = if (estado.ocupado) View.VISIBLE else View.GONE
        botones.forEach { it.isEnabled = !estado.ocupado }
        listOf(nombre, nit, telefono, correo, buscar).forEach { it.isEnabled = !estado.ocupado }
        criterio.isEnabled = !estado.ocupado
        guardar.isEnabled = !estado.ocupado && estado.seleccionado == null
        actualizar.isEnabled = !estado.ocupado && estado.seleccionado != null
        eliminar.isEnabled = actualizar.isEnabled
        if (revisionPintada != estado.revisionFormulario) {
            val c = estado.seleccionado
            nombre.setText(c?.nombre.orEmpty())
            nit.setText(c?.nit.orEmpty())
            telefono.setText(c?.telefono.orEmpty())
            correo.setText(c?.correo.orEmpty())
            revisionPintada = estado.revisionFormulario
        }
        resumen.text = "${estado.consulta} · ${estado.clientes.size} registros"
        if (filasPintadas != estado.clientes || idPintado != estado.seleccionado?.id) {
            filasPintadas = estado.clientes
            idPintado = estado.seleccionado?.id
            lista.removeAllViews()
            for (cliente in estado.clientes) {
                val fila = MaterialButton(this, null, com.google.android.material.R.attr.materialButtonOutlinedStyle)
                fila.text = "${if (cliente.id == idPintado) "✓ " else ""}ID ${cliente.id} · ${cliente.nombre}\nNIT: ${cliente.nit}\n${cliente.telefono}  ${cliente.correo}"
                fila.isAllCaps = false
                fila.cornerRadius=dp(12)
                fila.textSize=14f
                fila.setTextColor(Diseno.color(this,R.color.ng_text))
                fila.strokeColor=android.content.res.ColorStateList.valueOf(Diseno.color(this,R.color.ng_line))
                fila.gravity = android.view.Gravity.START or android.view.Gravity.CENTER_VERTICAL
                fila.setPadding(dp(14), dp(10), dp(14), dp(10))
                fila.layoutParams = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(8) }
                fila.setOnClickListener {
                    modelo.seleccionar(cliente)
                    mostrarFormulario()
                }
                lista.addView(fila)
            }
        }
        for (i in 0 until lista.childCount) lista.getChildAt(i).isEnabled = !estado.ocupado
    }

    private fun mostrarFormulario() {
        // Evita que el buscador retenga el foco y vuelva a desplazar la pantalla.
        currentFocus?.clearFocus()
        codigo.isFocusableInTouchMode = true
        codigo.requestFocus()
        val teclado = getSystemService(android.content.Context.INPUT_METHOD_SERVICE)
            as android.view.inputmethod.InputMethodManager
        teclado.hideSoftInputFromWindow(desplazamiento.windowToken, 0)
        // Espera a que los campos y las filas se hayan actualizado.
        desplazamiento.post { desplazamiento.smoothScrollTo(0, 0) }
    }

    private fun guardar(editar: Boolean) {
        val estado = modelo.estado.value ?: return
        val n = nombre.text.toString().trim()
        val ni = nit.text.toString().trim()
        val tel = telefono.text.toString().trim()
        val email = correo.text.toString().trim()
        if (n.isEmpty() || n.length > 150) { nombre.error = "Escribe un nombre de hasta 150 caracteres."; return }
        if (ni.length > 20) { nit.error = "Máximo 20 caracteres."; return }
        if (tel.length > 20) { telefono.error = "Máximo 20 caracteres."; return }
        if (email.length > 100 || (email.isNotEmpty() && !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches())) {
            correo.error = "Escribe un correo válido o deja el campo vacío."; return
        }
        conPermiso { modelo.guardar(Cliente(if (editar) estado.seleccionado?.id ?: 0 else 0, n, ni.ifBlank { "CF" }, tel, email), editar) }
    }

    private fun confirmarEliminar() {
        val c = modelo.estado.value?.seleccionado ?: return
        AlertDialog.Builder(this).setTitle("Eliminar cliente")
            .setMessage("¿Eliminar a ${c.nombre} (ID ${c.id})? Si tiene ventas asociadas, no podrá eliminarse.")
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Eliminar") { _, _ -> conPermiso { modelo.eliminar() } }.show()
    }

    private fun conPermiso(accion: () -> Unit) {
        // El proyecto original apunta a SDK 37: Android 17 protege la red local.
        val permiso = "android.permission.ACCESS_LOCAL_NETWORK"
        if (android.os.Build.VERSION.SDK_INT >= 37 &&
            androidx.core.content.ContextCompat.checkSelfPermission(this, permiso) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            permisoRed.launch(permiso)
        } else accion()
    }
    private fun dp(valor: Int) = (valor * resources.displayMetrics.density).toInt()
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("revision", revisionPintada)
        super.onSaveInstanceState(outState)
    }
}
