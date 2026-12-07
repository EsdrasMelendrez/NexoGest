const test=require('node:test');
const assert=require('node:assert/strict');
let state,backup,commits,rollbacks;
const cx={
 async beginTransaction(){backup=structuredClone(state);},
 async commit(){commits++;},async rollback(){state=backup;rollbacks++;},release(){},
 async execute(sql,p){
  if(sql.startsWith('SELECT * FROM ventas'))return [[...(state.venta?[state.venta]:[])]];
  if(sql.startsWith('SELECT * FROM detalle'))return [state.detalles];
  if(sql.includes('SELECT id_cliente'))return [[{id_cliente:1}]];
  if(sql.includes('SELECT id_sucursal FROM usuarios'))return [[{id_sucursal:1}]];
  if(sql.includes('SELECT id_sucursal FROM sucursales'))return [[{id_sucursal:1}]];
  if(sql.includes('SELECT * FROM productos'))return [[state.productos[p[0]]].filter(Boolean)];
  if(sql.startsWith('UPDATE productos')){state.productos[p[1]].stock=p[0];return [{}];}
  if(sql.startsWith('INSERT INTO ventas')){state.venta={id_venta:1,total:p[0],estado:p[2],version:1};return [{insertId:1}];}
  if(sql.startsWith('UPDATE ventas')){state.venta.total=p[0];state.venta.estado=p[2];state.venta.version++;return [{}];}
  if(sql.startsWith('DELETE FROM detalle')){state.detalles=[];return [{}];}
  if(sql.startsWith('DELETE FROM ventas')){state.venta=null;state.detalles=[];return [{}];}
  if(sql.startsWith('INSERT INTO detalle')){state.detalles.push({id_producto:p[1],cantidad:p[2],precio_unitario:p[3],subtotal:p[4]});return [{}];}
  throw Error('SQL no simulado: '+sql);
 }
};
const dbPath=require.resolve('../src/config/db');
require.cache[dbPath]={id:dbPath,filename:dbPath,loaded:true,exports:{getConnection:async()=>cx}};
const model=require('../src/modelo/ventaModel');
function reset(){state={venta:null,detalles:[],productos:{1:{nombre:'A',stock:10,precio_venta:'12.50'},2:{nombre:'B',stock:3,precio_venta:'2.00'}}};commits=rollbacks=0;}
function body(q=2){return {id_cliente:1,id_vendedor:1,id_sucursal:1,metodo_pago:'EFECTIVO',estado:'COMPLETADA',detalles:[{id_producto:1,cantidad:q}]};}
test('crear, actualizar, anular, reactivar y eliminar ajustan stock y detalle',async()=>{
 reset();await model.guardar(null,body());assert.equal(state.productos[1].stock,8);assert.equal(state.venta.total,'25.00');
 const b=body(3);b.version=1;state.productos[1].precio_venta='99.00';
 await model.guardar(1,b);assert.equal(state.productos[1].stock,7);assert.equal(state.venta.total,'37.50');
 b.version=2;b.estado='ANULADA';await model.guardar(1,b);assert.equal(state.productos[1].stock,10);
 b.version=3;b.estado='COMPLETADA';await model.guardar(1,b);assert.equal(state.productos[1].stock,7);
 await model.guardar(1,{},true,4);assert.equal(state.productos[1].stock,10);assert.equal(state.venta,null);assert.equal(state.detalles.length,0);
});
test('sin stock: rollback conserva encabezado, detalle y existencias',async()=>{
 reset();const b=body();b.detalles.push({id_producto:2,cantidad:4});
 await assert.rejects(model.guardar(null,b),/Stock insuficiente/);assert.equal(rollbacks,1);assert.equal(commits,0);assert.equal(state.productos[1].stock,10);assert.equal(state.venta,null);
});
test('edición obsoleta rechazada antes de cambiar stock',async()=>{
 reset();await model.guardar(null,body());const b=body(3);b.version=2;
 await assert.rejects(model.guardar(1,b),/venta cambió/);assert.equal(state.productos[1].stock,8);
});
test('servidor ignora precios enviados y rechaza cantidades inválidas',async()=>{
 reset();const b=body();b.detalles[0].precio_unitario='0.01';await model.guardar(null,b);assert.equal(state.venta.total,'25.00');
 await assert.rejects(model.guardar(null,body(0)));await assert.rejects(model.guardar(null,body(1.5)));
});
