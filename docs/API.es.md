# API REST — NexoGest

[English](API.md) · Español

Referencia del código fuente; no es una certificación de pruebas en ejecución. 32 rutas. Servidor local: `http://localhost:3010`

## Rutas

| Método | Ruta | Operación | HTTP |
|---|---|---|---|
| GET | `/` | Comprobar conexión SQL | 200 |
| POST | `/api/login` | Inicio de sesión | 200 |
| GET | `/api/clientes` | Listar | 200 |
| GET | `/api/clientes/:id` | Consultar | 200 |
| POST | `/api/clientes` | Crear | 201 |
| PUT | `/api/clientes/:id` | Actualizar | 200 |
| DELETE | `/api/clientes/:id` | Eliminar | 200 |
| GET | `/api/productos` | Listar | 200 |
| GET | `/api/productos/:id` | Consultar | 200 |
| POST | `/api/productos` | Crear | 201 |
| PUT | `/api/productos/:id` | Actualizar | 200 |
| DELETE | `/api/productos/:id` | Eliminar | 200 |
| GET | `/api/categorias` | Listar | 200 |
| GET | `/api/categorias/:id` | Consultar | 200 |
| POST | `/api/categorias` | Crear | 201 |
| PUT | `/api/categorias/:id` | Actualizar | 200 |
| DELETE | `/api/categorias/:id` | Eliminar | 200 |
| GET | `/api/vendedores` | Listar | 200 |
| GET | `/api/vendedores/:id` | Consultar | 200 |
| POST | `/api/vendedores` | Crear | 201 |
| PUT | `/api/vendedores/:id` | Actualizar | 200 |
| DELETE | `/api/vendedores/:id` | Eliminar | 200 |
| GET | `/api/sucursales` | Listar | 200 |
| GET | `/api/sucursales/:id` | Consultar | 200 |
| POST | `/api/sucursales` | Crear | 201 |
| PUT | `/api/sucursales/:id` | Actualizar | 200 |
| DELETE | `/api/sucursales/:id` | Eliminar | 200 |
| GET | `/api/ventas` | Listar | 200 |
| GET | `/api/ventas/:id` | Consultar | 200 |
| POST | `/api/ventas` | Crear | 201 |
| PUT | `/api/ventas/:id` | Actualizar | 200 |
| DELETE | `/api/ventas/:id` | Eliminar | 200 |

## Catálogos

GET de colección admite `?nombre=texto`; devuelve `ok`, `total`, `data`. GET por ID devuelve `ok`, `data`. POST devuelve `ok`, `data` (ID generado), `mensaje`. PUT conserva campos omitidos; PUT y DELETE devuelven `ok`, `mensaje`. `nombre` es obligatorio al crear. Productos requieren precio, costo y stock; stock puede ser cero. NIT vacío se convierte en CF. Vendedores se almacenan en usuarios con rol VENDEDOR; clave opcional de al menos ocho caracteres si se proporciona.

| Recurso | ID | Campos JSON |
|---|---|---|
| Clientes | `id_cliente` | `nombre`, `nit`, `direccion`, `telefono`, `email` |
| Productos | `id_producto` | `nombre`, `codigo_barras`, `descripcion`, `precio_venta`, `costo`, `stock`, `id_categoria` |
| Categorías | `id_categoria` | `nombre`, `descripcion` |
| Vendedores | `id_usuario` | `nombre`, `apellido`, `telefono`, `email`, `usuario`, `clave`, `id_sucursal` |
| Sucursales | `id_sucursal` | `nombre`, `direccion`, `telefono`, `departamento`, `municipio` |

## Inicio de sesión

Envía `usuario` y `clave` como JSON. Devuelve `ok` y `data` del usuario sin `password_hash`. Credenciales incorrectas: 401. No genera token ni protege las demás rutas.

## Ventas

Ejemplo ficticio de POST `/api/ventas` (los IDs deben existir):

```json
{"id_cliente":1,"id_vendedor":2,"id_sucursal":1,"id_cajero":null,"metodo_pago":"EFECTIVO","estado":"COMPLETADA","detalles":[{"id_producto":1,"cantidad":2}]}
```

Métodos: EFECTIVO, TARJETA, TRANSFERENCIA. Estados: COMPLETADA, ANULADA. Entre 1 y 200 productos distintos, cantidades enteras positivas. La sucursal debe coincidir con la del vendedor. El servidor calcula precios y totales, conserva precios históricos al editar y ajusta stock en transacciones. PUT requiere el cuerpo completo y `version`; DELETE requiere `?version=1` (usar versión vigente). GET de colección devuelve `ok`, `data`; GET por ID incluye `detalles`. Las escrituras devuelven `ok`, `data` con `id_venta`, `mensaje`.

## Errores y alcance

Errores JSON: `ok:false`, `mensaje`. 400 validación; 401 credenciales; 404 registro/ruta; 409 duplicados, referencias, stock o concurrencia; 500 error interno. HTTP local, CORS permisivo, límite JSON 200 KB. No exponer a Internet. Ver [instalación](setup.md). Código: `backend/src/app.js`, `rutas/`, `controlador/`, `modelo/`.
