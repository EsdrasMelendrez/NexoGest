# Database — NexoGest

English · [Español](DATABASE.es.md)

Relational schema `posdb`: seven tables. Diagram of the SQL schema plus additional migration; not an inspection of a running database.

```mermaid
erDiagram
    SUCURSALES {
        int id_sucursal PK
        varchar nombre
        text direccion
        varchar telefono
        varchar departamento
        varchar municipio
    }
    CATEGORIAS {
        int id_categoria PK
        varchar nombre
        text descripcion
    }
    USUARIOS {
        int id_usuario PK
        varchar nombre
        varchar usuario UK
        varchar password_hash
        enum rol
        int id_sucursal FK
        varchar apellido
        varchar telefono
        varchar email
    }
    CLIENTES {
        int id_cliente PK
        varchar nit
        varchar nombre
        text direccion
        varchar email
        varchar telefono
    }
    PRODUCTOS {
        int id_producto PK
        varchar codigo_barras UK
        varchar nombre
        text descripcion
        decimal precio_venta
        decimal costo
        int stock
        int id_categoria FK
    }
    VENTAS {
        int id_venta PK
        datetime fecha_hora
        decimal total
        enum metodo_pago
        varchar estado
        int id_cliente FK
        int id_vendedor FK
        int id_cajero FK
        int id_sucursal FK
        int version
    }
    DETALLE_VENTAS {
        int id_ventadet PK
        int id_venta FK
        int id_producto FK
        int cantidad
        decimal precio_unitario
        decimal subtotal
    }
    SUCURSALES |o--o{ USUARIOS : id_sucursal
    CATEGORIAS |o--o{ PRODUCTOS : id_categoria
    CLIENTES |o--o{ VENTAS : id_cliente
    USUARIOS |o--o{ VENTAS : id_vendedor
    USUARIOS |o--o{ VENTAS : id_cajero
    SUCURSALES |o--o{ VENTAS : id_sucursal
    VENTAS |o--o{ DETALLE_VENTAS : id_venta
    PRODUCTOS |o--o{ DETALLE_VENTAS : id_producto
```

Schema foreign keys allow NULL; the API requires valid customer, seller, branch and details for sales. Deleting an assigned branch or category sets the user or product reference to NULL respectively; deleting a sale cascades to its details. Other references do not specify cascading deletion. `usuario` and `codigo_barras` are unique in the original schema.

The migration adds surname, phone and email to users; department and municipality to branches; and `version` to sales for concurrency control. `backend/scripts/control-duplicados.js` adds further uniqueness rules if successfully applied. See [setup](setup.md). Do not run migrations on existing data without backup and review.
