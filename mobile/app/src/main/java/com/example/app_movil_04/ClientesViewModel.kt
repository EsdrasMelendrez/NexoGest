package com.example.app_movil_04

import android.app.Application
import android.os.Handler
import android.os.Looper
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.app_movil_04.servicios.ApiClient
import com.example.app_movil_04.servicios.ApiException
import com.example.app_movil_04.servicios.ClienteRepository
import java.util.concurrent.Executors

/** Conserva la operación en curso al girar la pantalla y evita congelar la interfaz. */
data class EstadoClientes(
    val url: String,
    val ocupado: Boolean = false,
    val clientes: List<Cliente> = emptyList(), // Únicamente la última respuesta de la API.
    val seleccionado: Cliente? = null,
    val mensaje: String = "Pulsa Listar para consultar los clientes.",
    val revisionFormulario: Int = 0,
    val consulta: String = "Sin consulta"
)

class ClientesViewModel(aplicacion: Application) : AndroidViewModel(aplicacion) {
    private val mutable = MutableLiveData(EstadoClientes(Conexion.URL_BASE))
    val estado: LiveData<EstadoClientes> = mutable
    private val ejecutor = Executors.newSingleThreadExecutor()
    private val principal = Handler(Looper.getMainLooper())
    private var cerrado = false

    private fun actual(): EstadoClientes = checkNotNull(mutable.value)
    fun seleccionar(cliente: Cliente) {
        if (actual().ocupado) return
        mutable.value = actual().copy(seleccionado = cliente,
            revisionFormulario = actual().revisionFormulario + 1,
            mensaje = "Cliente ${cliente.id} seleccionado. Puedes editarlo o eliminarlo.")
    }
    fun nuevo() {
        if (actual().ocupado) return
        mutable.value = actual().copy(seleccionado = null,
            revisionFormulario = actual().revisionFormulario + 1,
            mensaje = "Nuevo cliente: completa el formulario y pulsa Guardar.")
    }
    private fun ejecutar(tarea: (ClienteRepository, EstadoClientes) -> EstadoClientes) {
        val antes = actual()
        if (antes.ocupado) return
        mutable.value = antes.copy(ocupado = true, mensaje = "Consultando clientes…")
        ejecutor.execute {
            val resultado = try {
                tarea(ClienteRepository(ApiClient(antes.url)), antes).copy(ocupado = false)
            } catch (error: Exception) {
                antes.copy(ocupado = false, mensaje = error.message ?: "No se pudo completar la operación.")
            }
            principal.post { if (!cerrado) mutable.value = resultado }
        }
    }
    fun listar() = ejecutar { repo, antes ->
        val datos = repo.listar()
        antes.copy(clientes = datos, seleccionado = null,
            revisionFormulario = antes.revisionFormulario + 1,
            consulta = "Todos los clientes", mensaje = "${datos.size} clientes encontrados.")
    }
    fun buscar(criterio: Int, texto: String) = ejecutar { repo, antes ->
        val datos = repo.buscar(criterio, texto)
        val tipo = listOf("ID exacto", "Inicio del nombre", "NIT exacto").getOrElse(criterio) { "Búsqueda" }
        antes.copy(clientes = datos, seleccionado = null,
            revisionFormulario = antes.revisionFormulario + 1, consulta = "$tipo: ${texto.trim()}",
            mensaje = if (datos.isEmpty()) "No hay coincidencias." else "${datos.size} coincidencias. Toca un cliente para seleccionarlo.")
    }
    fun guardar(cliente: Cliente, editar: Boolean) = ejecutar { repo, antes ->
        if (editar) {
            require(antes.seleccionado?.id == cliente.id) { "Selecciona de nuevo el cliente." }
            if (antes.seleccionado == cliente) return@ejecutar antes.copy(mensaje = "Modifica los campos antes de actualizar.")
        } else require(antes.seleccionado == null) { "Pulsa Nuevo antes de crear otro cliente." }
        val id = try {
            if (editar) { repo.actualizar(cliente); cliente.id } else repo.crear(cliente)
        } catch (e: ApiException) { throw e }
        catch (e: Exception) {
            throw IllegalStateException("No se pudo confirmar el guardado. Pulsa Listar antes de repetirlo para evitar duplicados. ${e.message}")
        }
        despuesDeGuardar(antes, "Cliente $id ${if (editar) "actualizado" else "guardado"}.")
    }
    fun eliminar() = ejecutar { repo, antes ->
        val cliente = requireNotNull(antes.seleccionado) { "Selecciona un cliente." }
        try { repo.eliminar(cliente.id) }
        catch (e: ApiException) { throw e }
        catch (e: Exception) { throw IllegalStateException("No se pudo confirmar la eliminación. Pulsa Listar antes de repetirla. ${e.message}") }
        despuesDeGuardar(antes, "Cliente ${cliente.id} eliminado.")
    }
    private fun despuesDeGuardar(antes: EstadoClientes, mensaje: String): EstadoClientes {
        return antes.copy(clientes = emptyList(), seleccionado = null,
            revisionFormulario = antes.revisionFormulario + 1, consulta = "Sin consulta",
            mensaje = "$mensaje Pulsa Listar para consultar los clientes.")
    }
    override fun onCleared() {
        cerrado = true
        ejecutor.shutdownNow()
        super.onCleared()
    }
}
