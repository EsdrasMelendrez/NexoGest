# REST API — NexoGest

English · [Español](API.es.md)

Reference derived from source code; not a certification of runtime tests. 32 routes. Local server: `http://localhost:3010`

## Routes

| Method | Path | Operation | HTTP |
|---|---|---|---|
| GET | `/` | Check SQL connection | 200 |
| POST | `/api/login` | Login | 200 |
| GET | `/api/clientes` | List | 200 |
| GET | `/api/clientes/:id` | Get | 200 |
| POST | `/api/clientes` | Create | 201 |
| PUT | `/api/clientes/:id` | Update | 200 |
| DELETE | `/api/clientes/:id` | Delete | 200 |
| GET | `/api/productos` | List | 200 |
| GET | `/api/productos/:id` | Get | 200 |
| POST | `/api/productos` | Create | 201 |
| PUT | `/api/productos/:id` | Update | 200 |
| DELETE | `/api/productos/:id` | Delete | 200 |
| GET | `/api/categorias` | List | 200 |
| GET | `/api/categorias/:id` | Get | 200 |
| POST | `/api/categorias` | Create | 201 |
| PUT | `/api/categorias/:id` | Update | 200 |
| DELETE | `/api/categorias/:id` | Delete | 200 |
| GET | `/api/vendedores` | List | 200 |
| GET | `/api/vendedores/:id` | Get | 200 |
| POST | `/api/vendedores` | Create | 201 |
| PUT | `/api/vendedores/:id` | Update | 200 |
| DELETE | `/api/vendedores/:id` | Delete | 200 |
| GET | `/api/sucursales` | List | 200 |
| GET | `/api/sucursales/:id` | Get | 200 |
| POST | `/api/sucursales` | Create | 201 |
| PUT | `/api/sucursales/:id` | Update | 200 |
| DELETE | `/api/sucursales/:id` | Delete | 200 |
| GET | `/api/ventas` | List | 200 |
| GET | `/api/ventas/:id` | Get | 200 |
| POST | `/api/ventas` | Create | 201 |
| PUT | `/api/ventas/:id` | Update | 200 |
| DELETE | `/api/ventas/:id` | Delete | 200 |

## Catalogs

Collection GET accepts `?nombre=text` and returns `ok`, `total`, `data`. GET by ID returns `ok`, `data`. POST returns `ok`, `data` (generated ID), `mensaje`. PUT preserves omitted fields; PUT and DELETE return `ok`, `mensaje`. `nombre` is required on creation. Products require price, cost and stock; stock may be zero. Empty NIT defaults to CF. Sellers are stored as users with role VENDEDOR; optional password must be at least eight characters if supplied.

| Resource | ID | JSON fields |
|---|---|---|
| Customers | `id_cliente` | `nombre`, `nit`, `direccion`, `telefono`, `email` |
| Products | `id_producto` | `nombre`, `codigo_barras`, `descripcion`, `precio_venta`, `costo`, `stock`, `id_categoria` |
| Categories | `id_categoria` | `nombre`, `descripcion` |
| Sellers | `id_usuario` | `nombre`, `apellido`, `telefono`, `email`, `usuario`, `clave`, `id_sucursal` |
| Branches | `id_sucursal` | `nombre`, `direccion`, `telefono`, `departamento`, `municipio` |

## Login

Send `usuario` and `clave` as JSON. Returns `ok` and user `data` without `password_hash`. Invalid credentials: 401. No token is issued and other routes are not protected.

## Sales

Synthetic POST `/api/ventas` example (IDs must exist):

```json
{"id_cliente":1,"id_vendedor":2,"id_sucursal":1,"id_cajero":null,"metodo_pago":"EFECTIVO","estado":"COMPLETADA","detalles":[{"id_producto":1,"cantidad":2}]}
```

Payment methods: EFECTIVO, TARJETA, TRANSFERENCIA. States: COMPLETADA, ANULADA. Use 1–200 distinct products and positive integer quantities. Branch must match the seller. The server computes prices and totals, preserves historical prices on edits and adjusts stock transactionally. PUT requires the full body and `version`; DELETE requires `?version=1` (use current version). Collection GET returns `ok`, `data`; GET by ID includes `detalles`. Writes return `ok`, `data` containing `id_venta`, and `mensaje`.

## Errors and scope

JSON errors: `ok:false`, `mensaje`. 400 validation; 401 credentials; 404 record/route; 409 duplicates, references, stock or concurrency; 500 internal error. Local HTTP, permissive CORS, 200 KB JSON limit. Do not expose to the internet. See [setup](setup.md). Source: `backend/src/app.js`, `rutas/`, `controlador/`, `modelo/`.
