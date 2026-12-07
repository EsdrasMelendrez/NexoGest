const db=require('../config/db');
const {entero,centavos,dinero,fallo}=require('../validacion');
const consulta=`SELECT v.*, c.nombre AS cliente_nombre,
 CONCAT(u.nombre,' ',COALESCE(u.apellido,'')) AS vendedor_nombre,
 s.nombre AS sucursal_nombre FROM ventas v
 LEFT JOIN clientes c ON c.id_cliente=v.id_cliente
 LEFT JOIN usuarios u ON u.id_usuario=v.id_vendedor
 LEFT JOIN sucursales s ON s.id_sucursal=v.id_sucursal`;
async function listar() {
 const [filas]=await db.query(consulta+' ORDER BY v.id_venta DESC');
 return filas;
}
async function obtener(identificador) {
 const id=entero(identificador,'Venta');
 const conexion=await db.getConnection();
 try {
  await conexion.beginTransaction();
  const [filas]=await conexion.execute(consulta+' WHERE v.id_venta=?',[id]);
  if(!filas.length) throw fallo('Venta no encontrada.',404);
  const [detalles]=await conexion.execute(`SELECT d.*,p.nombre AS producto_nombre FROM detalle_ventas d
   JOIN productos p ON p.id_producto=d.id_producto WHERE d.id_venta=? ORDER BY d.id_ventadet`,[id]);
  await conexion.commit();
  return {...filas[0],detalles};
 } catch(e) { await conexion.rollback();throw e; } finally { conexion.release(); }
}
async function guardar(identificador,b={},eliminar=false,versionEliminar=null) {
 const id=identificador?entero(identificador,'Venta'):null;
 let nuevo=null;
 if(!eliminar) {
  nuevo={id_cliente:entero(b.id_cliente,'Cliente'),id_vendedor:entero(b.id_vendedor,'Vendedor'),
   id_sucursal:entero(b.id_sucursal,'Sucursal'),id_cajero:b.id_cajero==null?null:entero(b.id_cajero,'Cajero'),
   metodo_pago:b.metodo_pago,estado:b.estado,detalles:b.detalles};
  if(!['EFECTIVO','TARJETA','TRANSFERENCIA'].includes(nuevo.metodo_pago)) throw fallo('Método de pago inválido.');
  if(!['COMPLETADA','ANULADA'].includes(nuevo.estado)) throw fallo('Estado inválido.');
  if(!Array.isArray(nuevo.detalles)||!nuevo.detalles.length||nuevo.detalles.length>200) throw fallo('Agregue entre 1 y 200 productos.');
  const usados=new Set();
  nuevo.detalles=nuevo.detalles.map(d=>{
   const producto=entero(d.id_producto,'Producto'),cantidad=entero(d.cantidad,'Cantidad');
   if(usados.has(producto)) throw fallo('Producto repetido en el detalle.');
   usados.add(producto);return {id_producto:producto,cantidad};
  });
 }
 const cx=await db.getConnection();
 try {
  await cx.beginTransaction();
  let anterior=null,detallesAnteriores=[];
  if(id) {
   const [ventas]=await cx.execute('SELECT * FROM ventas WHERE id_venta=? FOR UPDATE',[id]);
   if(!ventas.length) throw fallo('Venta no encontrada.',404);
   anterior=ventas[0];
   const version=eliminar?versionEliminar:b.version;
   if(entero(version,'Versión')!==anterior.version) throw fallo('La venta cambió. Cargue el historial nuevamente.',409);
   [detallesAnteriores]=await cx.execute('SELECT * FROM detalle_ventas WHERE id_venta=?',[id]);
  }
  if(nuevo) {
   const [clientes]=await cx.execute('SELECT id_cliente FROM clientes WHERE id_cliente=? LOCK IN SHARE MODE',[nuevo.id_cliente]);
   if(!clientes.length) throw fallo('El cliente ya no existe.',409);
   const [vendedores]=await cx.execute("SELECT id_sucursal FROM usuarios WHERE id_usuario=? AND rol='VENDEDOR' LOCK IN SHARE MODE",[nuevo.id_vendedor]);
   if(!vendedores.length) throw fallo('El vendedor ya no existe.',409);
   if(vendedores[0].id_sucursal!==nuevo.id_sucursal) throw fallo('Seleccione la sucursal asignada al vendedor.');
   const [sucursales]=await cx.execute('SELECT id_sucursal FROM sucursales WHERE id_sucursal=? LOCK IN SHARE MODE',[nuevo.id_sucursal]);
   if(!sucursales.length) throw fallo('Sucursal inexistente.',409);
   if(nuevo.id_cajero) {
    const [usuarios]=await cx.execute('SELECT id_usuario FROM usuarios WHERE id_usuario=? LOCK IN SHARE MODE',[nuevo.id_cajero]);
    if(!usuarios.length) throw fallo('Usuario de sesión inexistente.',409);
   }
  }
  const ids=[...new Set([...detallesAnteriores.map(d=>d.id_producto),...(nuevo?nuevo.detalles.map(d=>d.id_producto):[])])].sort((a,b)=>a-b);
  const productos=new Map();
  // Bloquear en orden de ID reduce interbloqueos; evita sobreventa concurrente.
  for(const producto of ids) {
   const [filas]=await cx.execute('SELECT * FROM productos WHERE id_producto=? FOR UPDATE',[producto]);
   if(!filas.length) throw fallo('Producto inexistente.',409);
   productos.set(producto,filas[0]);
  }
  const cambios=new Map(ids.map(id=>[id,0]));
  if(anterior && anterior.estado==='COMPLETADA')
   for(const d of detallesAnteriores) cambios.set(d.id_producto,cambios.get(d.id_producto)+d.cantidad);
  let total=0;
  if(nuevo) for(const d of nuevo.detalles) {
   const guardado=detallesAnteriores.find(x=>x.id_producto===d.id_producto);
   // Mantener precio histórico al editar; precio actual de BD para productos nuevos.
   const precio=centavos(guardado?guardado.precio_unitario:productos.get(d.id_producto).precio_venta);
   d.precio_unitario=dinero(precio);d.subtotal=dinero(precio*d.cantidad);total+=precio*d.cantidad;
   if(nuevo.estado==='COMPLETADA') cambios.set(d.id_producto,cambios.get(d.id_producto)-d.cantidad);
  }
  for(const [pid,cambio] of cambios) {
   const stock=productos.get(pid).stock+cambio;
   if(stock<0||stock>2147483647) throw fallo('Stock insuficiente o fuera de rango: '+productos.get(pid).nombre,409);
   await cx.execute('UPDATE productos SET stock=? WHERE id_producto=?',[stock,pid]);
  }
  let idVenta=id;
  if(eliminar) await cx.execute('DELETE FROM ventas WHERE id_venta=?',[id]);
  else {
   const valores=[dinero(total),nuevo.metodo_pago,nuevo.estado,nuevo.id_cliente,nuevo.id_vendedor,nuevo.id_cajero,nuevo.id_sucursal];
   if(id) {
    await cx.execute(`UPDATE ventas SET total=?,metodo_pago=?,estado=?,id_cliente=?,id_vendedor=?,id_cajero=?,id_sucursal=?,version=version+1 WHERE id_venta=?`,[...valores,id]);
    await cx.execute('DELETE FROM detalle_ventas WHERE id_venta=?',[id]);
   } else {
    const [r]=await cx.execute('INSERT INTO ventas (total,metodo_pago,estado,id_cliente,id_vendedor,id_cajero,id_sucursal) VALUES (?,?,?,?,?,?,?)',valores);
    idVenta=r.insertId;
   }
   for(const d of nuevo.detalles) await cx.execute('INSERT INTO detalle_ventas (id_venta,id_producto,cantidad,precio_unitario,subtotal) VALUES (?,?,?,?,?)',
    [idVenta,d.id_producto,d.cantidad,d.precio_unitario,d.subtotal]);
  }
  await cx.commit();return {id_venta:idVenta};
 } catch(e) { await cx.rollback();throw e; } finally { cx.release(); }
}
module.exports={listar,obtener,guardar};
