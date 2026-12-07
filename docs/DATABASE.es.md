# Base de datos — NexoGest

[English](DATABASE.md) · Español

Esquema relacional `posdb`: siete tablas. Diagrama del esquema SQL con la migración adicional; no representa una inspección de la base activa.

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

Las claves foráneas del esquema permiten NULL; la API exige cliente, vendedor, sucursal y detalles válidos para registrar ventas. Eliminar sucursal o categoría asignada establece NULL en usuarios o productos respectivamente; eliminar una venta elimina sus detalles en cascada. Las demás referencias no especifican cascada. `usuario` y `codigo_barras` son únicos en el esquema original.

La migración añade apellido, teléfono y correo a usuarios; departamento y municipio a sucursales; y `version` a ventas para control de concurrencia. El script `backend/scripts/control-duplicados.js` añade reglas de unicidad adicionales si se aplica correctamente. Consulta [instalación](setup.md). No ejecutes las migraciones sobre datos existentes sin respaldo y revisión.
