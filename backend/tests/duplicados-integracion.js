'use strict';
// Usar únicamente en un servidor de pruebas autorizado.
const mysql=require('mysql2/promise'), assert=require('node:assert/strict'), crypto=require('node:crypto');
if (!process.env.NG_TEST_HOST || !process.env.NG_TEST_USER) {
 console.error('Define NG_TEST_HOST y NG_TEST_USER del servidor de pruebas. Opcionales NG_TEST_PORT y NG_TEST_PASSWORD.');
 process.exit(1);
}
const conexion={host:process.env.NG_TEST_HOST,user:process.env.NG_TEST_USER,port:Number(process.env.NG_TEST_PORT||3306),password:process.env.NG_TEST_PASSWORD||''};
const base='nexogest_test_'+crypto.randomBytes(8).toString('hex');
let pool,admin,creada=false;
(async()=>{
 admin=await mysql.createConnection({...conexion,multipleStatements:true});
 await admin.query('CREATE DATABASE '+base);creada=true;
 await admin.query('USE '+base);
 await admin.query("-- 1. Sucursales\nCREATE TABLE sucursales (\n    id_sucursal INT AUTO_INCREMENT PRIMARY KEY,\n    nombre VARCHAR(100) NOT NULL,\n    direccion TEXT,\n    telefono VARCHAR(20)\n);\n\n-- 2. Categor\u00edas\nCREATE TABLE categorias (\n    id_categoria INT AUTO_INCREMENT PRIMARY KEY,\n    nombre VARCHAR(100) NOT NULL,\n    descripcion TEXT\n);\n\n-- 3. Usuarios (Administradores, Cajeros y Vendedores)\nCREATE TABLE usuarios (\n    id_usuario INT AUTO_INCREMENT PRIMARY KEY,\n    nombre VARCHAR(100) NOT NULL,\n    usuario VARCHAR(50) UNIQUE NOT NULL,\n    password_hash VARCHAR(255) NOT NULL,\n    rol ENUM('ADMINISTRADOR', 'CAJERO', 'VENDEDOR') NOT NULL,\n    id_sucursal INT,\n    FOREIGN KEY (id_sucursal) REFERENCES sucursales(id_sucursal) ON DELETE SET NULL\n);\n\n-- 4. Clientes\nCREATE TABLE clientes (\n    id_cliente INT AUTO_INCREMENT PRIMARY KEY,\n    nit VARCHAR(20) DEFAULT 'CF',\n    nombre VARCHAR(150) NOT NULL,\n    direccion TEXT,\n    email VARCHAR(100),\n    telefono VARCHAR(20)\n);\n\n-- 5. Productos\nCREATE TABLE productos (\n    id_producto INT AUTO_INCREMENT PRIMARY KEY,\n    codigo_barras VARCHAR(50) UNIQUE,\n    nombre VARCHAR(150) NOT NULL,\n    descripcion TEXT,\n    precio_venta DECIMAL(10, 2) NOT NULL,\n    costo DECIMAL(10, 2) NOT NULL,\n    stock INT NOT NULL DEFAULT 0,\n    id_categoria INT,\n    FOREIGN KEY (id_categoria) REFERENCES categorias(id_categoria) ON DELETE SET NULL\n);\n\n-- 6. Ventas (Cabecera con Vendedor y Sucursal)\nCREATE TABLE ventas (\n    id_venta INT AUTO_INCREMENT PRIMARY KEY,\n    fecha_hora DATETIME DEFAULT CURRENT_TIMESTAMP,\n    total DECIMAL(10, 2) NOT NULL,\n    metodo_pago ENUM('EFECTIVO', 'TARJETA', 'TRANSFERENCIA') NOT NULL,\n    estado VARCHAR(20) DEFAULT 'COMPLETADA',\n    id_cliente INT,\n    id_vendedor INT,\n    id_cajero INT,\n    id_sucursal INT,\n    FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente),\n    FOREIGN KEY (id_vendedor) REFERENCES usuarios(id_usuario),\n    FOREIGN KEY (id_cajero) REFERENCES usuarios(id_usuario),\n    FOREIGN KEY (id_sucursal) REFERENCES sucursales(id_sucursal)\n);\n\n-- 7. Detalle de Ventas\nCREATE TABLE detalle_ventas (\n    id_ventadet INT AUTO_INCREMENT PRIMARY KEY,\n    id_venta INT,\n    id_producto INT,\n    cantidad INT NOT NULL,\n    precio_unitario DECIMAL(10, 2) NOT NULL,\n    subtotal DECIMAL(10, 2) NOT NULL,\n    FOREIGN KEY (id_venta) REFERENCES ventas(id_venta) ON DELETE CASCADE,\n    FOREIGN KEY (id_producto) REFERENCES productos(id_producto)\n);\nALTER TABLE usuarios ADD apellido VARCHAR(100), ADD telefono VARCHAR(20), ADD email VARCHAR(100);\nALTER TABLE sucursales ADD departamento VARCHAR(100), ADD municipio VARCHAR(100);\nALTER TABLE ventas ADD version INT NOT NULL DEFAULT 1;");
 pool=mysql.createPool({...conexion,database:base,connectionLimit:12});
 const config=require.resolve('../src/config/db');
 require.cache[config]={id:config,filename:config,loaded:true,exports:pool};
 const {revisar,aplicar}=require('../scripts/control-duplicados');
 const c=await pool.getConnection();
 await c.query("INSERT INTO categorias(nombre) VALUES ('TEST'),('test')");
 assert.ok((await revisar(c)).some(x=>x.regla==='uq_ng_categoria_nombre'));
 assert.equal((await aplicar(c)).aplicado,false);
 assert.equal((await c.query("SHOW COLUMNS FROM usuarios LIKE 'ng_%'"))[0].length,0);
 await c.query('DELETE FROM categorias');assert.equal((await aplicar(c)).aplicado,true);assert.equal((await aplicar(c)).aplicado,true);
 c.release();
 const vendedor=require('../src/modelo/vendedorModel'),cliente=require('../src/modelo/clienteModel'),producto=require('../src/modelo/productoModel'),sucursal=require('../src/modelo/sucursalModel'),categoria=require('../src/modelo/categoriaModel');
 const rechazo=async(accion,fragmento)=>assert.rejects(accion,e=>e.status===409 && e.message.includes(fragmento));
 const sede=await sucursal.crear({nombre:'Central',direccion:'Calle 1',telefono:'1111'});
 await rechazo(()=>sucursal.crear({nombre:' central ',direccion:'CALLE 1',telefono:'11-11'}),'sucursal');
 const datos={nombre:'Ana',apellido:'Lopez',email:'ana@example.com',telefono:'5555-0001',id_sucursal:sede.id_sucursal};
 const v=await vendedor.crear(datos);
 await rechazo(()=>vendedor.crear({...datos,nombre:'Otra',telefono:'6666'}),'correo');
 await rechazo(()=>vendedor.crear({...datos,nombre:'Otra',email:'otro@example.com',telefono:'(5555) 0001'}),'teléfono');
 await vendedor.actualizar(v.id_usuario,datos);
 const b=await vendedor.crear({...datos,nombre:'B',email:'b@example.com',telefono:'8888'});
 await rechazo(()=>vendedor.actualizar(b.id_usuario,{email:' ANA@EXAMPLE.COM '}),'correo');
 const d=await vendedor.crear({nombre:'Sin contacto',id_sucursal:sede.id_sucursal});
 await rechazo(()=>vendedor.crear({nombre:'Sin contacto',id_sucursal:sede.id_sucursal}),'datos');
 const resultados=await Promise.allSettled(Array.from({length:10},()=>vendedor.crear({...datos,nombre:'Concurrente',email:'concurrente@example.com',telefono:'7777'})));
 assert.equal(resultados.filter(r=>r.status==='fulfilled').length,1);
 assert.equal(resultados.filter(r=>r.status==='rejected' && r.reason.status===409).length,9);
 await cliente.crear({nombre:'Cliente A',nit:'CF',email:'a@x.com',telefono:'1000'});
 await cliente.crear({nombre:'Cliente B',nit:'CF',telefono:'1000'});
 await rechazo(()=>cliente.crear({nombre:'Cliente C',email:'A@X.COM',telefono:'10-00'}),'correo y teléfono');
 await cliente.crear({nombre:'Fiscal',nit:'123-4'});
 await rechazo(()=>cliente.crear({nombre:'Fiscal dos',nit:'1234'}),'NIT');
 await rechazo(()=>cliente.crear({nombre:'Cliente B',nit:'CF',telefono:'1000'}),'datos');
 const cat=await categoria.crear({nombre:'Tecnología'});
 await rechazo(()=>categoria.crear({nombre:'tecnología'}),'categoría');
 const pr={nombre:'Mouse',precio_venta:'10',costo:'5',stock:5,id_categoria:cat.id_categoria};
 const p=await producto.crear(pr);
 await rechazo(()=>producto.crear({...pr,stock:99,precio_venta:15}),'producto');
 await producto.actualizar(p.id_producto,{stock:9});
 // Escritura directa y concurrencia quedan protegidas por los índices.
 await assert.rejects(()=>pool.query("INSERT INTO categorias(nombre) VALUES ('Tecnología')"),e=>e.code==='ER_DUP_ENTRY');
 console.log('OK MariaDB: preflight sin cambios, migración repetible, cinco catálogos, edición propia, correo/teléfono normalizados, CF, concurrencia 1/10, escritura directa.');
})().catch(e=>{console.error(e);process.exitCode=1}).finally(async()=>{
 if(pool)await pool.end();
 if(admin){if(creada)await admin.query('DROP DATABASE '+base);await admin.end();}
});
