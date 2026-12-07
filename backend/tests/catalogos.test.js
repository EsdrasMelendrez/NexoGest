const test=require('node:test');const assert=require('node:assert/strict');
let consultas=[],anterior={id_producto:1,nombre:'Original',codigo_barras:'ABC',descripcion:'Descripción',precio_venta:'10.00',costo:'6.00',stock:8,id_categoria:2};
const dbPath=require.resolve('../src/config/db');
require.cache[dbPath]={id:dbPath,filename:dbPath,loaded:true,exports:{execute:async(sql,p)=>{consultas.push({sql,p});if(sql.startsWith('SELECT *'))return [[anterior]];return [{insertId:15,affectedRows:1}];}}};
const productos=require('../src/modelo/productoModel');const clientes=require('../src/modelo/clienteModel');
test('editar producto preserva campos no enviados',async()=>{
 consultas=[];await productos.actualizar(1,{nombre:'Editado'});
 const update=consultas.at(-1);assert.deepEqual(update.p,['Editado','ABC','Descripción','10.00','6.00',8,2,1]);
});
test('crear cliente usa parámetros y NIT CF',async()=>{
 consultas=[];await clientes.crear({nombre:"O'Brien",telefono:'5555'});
 assert.ok(consultas[0].sql.includes('VALUES (?,?,?,?,?)'));assert.equal(consultas[0].p[0],"O'Brien");assert.equal(consultas[0].p[1],'CF');
});
test('producto rechaza costo ausente y números inválidos',async()=>{
 await assert.rejects(productos.crear({nombre:'X',precio_venta:'2.00',stock:1}));
 await assert.rejects(productos.crear({nombre:'X',precio_venta:'2.00',costo:'1.00',stock:-1}));
});
