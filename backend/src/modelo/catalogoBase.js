const db=require('../config/db');
const {texto,entero,centavos,dinero,fallo}=require('../validacion');
const {hash}=require('../seguridad');
const crypto=require('node:crypto');
const traducirDuplicado=require('../erroresDuplicados');
module.exports=function(ruta,d) {
 const filtro=ruta==='vendedores' ? " AND rol='VENDEDOR'" : '';
 const columnas=d.campos.filter(c=>c!=='password_hash').concat(d.id).join(',');
 async function datos(body, anterior={}) {
  const v={...anterior,...body}; const salida={};
  for(const [c,max] of Object.entries(d.limites)) salida[c]=texto(v[c],c,max,c==='nombre');
  if(ruta==='clientes') salida.nit=salida.nit||'CF';
  if(ruta==='productos') {
   salida.codigo_barras=salida.codigo_barras||null;
   salida.precio_venta=dinero(centavos(v.precio_venta,'Precio'));
   salida.costo=dinero(centavos(v.costo,'Costo'));
   salida.stock=entero(v.stock,'Stock',0);
   salida.id_categoria=v.id_categoria==null?null:entero(v.id_categoria,'Categoría');
  }
  if(ruta==='vendedores') {
   salida.usuario=salida.usuario||('vendedor_'+crypto.randomUUID().replaceAll('-','').slice(0,20));
   salida.rol='VENDEDOR';
   salida.id_sucursal=v.id_sucursal==null?null:entero(v.id_sucursal,'Sucursal');
   salida.password_hash=anterior.password_hash;
   if(body.clave) {
    const clave=texto(body.clave,'Clave',128,true);
    if(clave.length<8) throw fallo('La clave debe tener al menos 8 caracteres.');
    salida.password_hash=await hash(clave);
   }
   if(!salida.password_hash) salida.password_hash=await hash(crypto.randomBytes(32).toString('hex'));
  }
  // Conservar dirección nula de Clientes si no fue editada.
  if(ruta==='clientes' && v.direccion==null) salida.direccion=null;
  return d.campos.map(c=>salida[c]);
 }

 return {
  async listar(nombre='',q=null) {
   const busqueda=texto(q==null?nombre:q,'Búsqueda',150);
   const campos=q==null?['nombre']:[d.id,...Object.keys(d.limites)];
   const condiciones=campos.map(c=>`LOCATE(LOWER(?),LOWER(COALESCE(CAST(${c} AS CHAR),'')))>0`).join(' OR ');
   const [filas]=await db.execute(`SELECT ${columnas} FROM ${d.tabla} WHERE 1=1${filtro} AND (${condiciones}) ORDER BY ${d.id}`,campos.map(()=>busqueda));
   return filas;
  },
  async obtener(id) {
   const [filas]=await db.execute(`SELECT ${columnas} FROM ${d.tabla} WHERE ${d.id}=?${filtro}`,[entero(id,'ID')]);
   if(!filas.length) throw fallo('Registro no encontrado.',404);return filas[0];
  },
  async crear(body) {
   const valores=await datos(body);
   const [r]=await db.execute(`INSERT INTO ${d.tabla} (${d.campos.join(',')}) VALUES (${d.campos.map(()=>'?').join(',')})`,valores).catch(error=>{throw traducirDuplicado(error);});
   return {[d.id]:r.insertId};
  },
  async actualizar(id,body) {
   id=entero(id,'ID');
   const [filas]=await db.execute(`SELECT * FROM ${d.tabla} WHERE ${d.id}=?${filtro}`,[id]);
   if(!filas.length) throw fallo('Registro no encontrado.',404);
   const valores=await datos(body,filas[0]);
   await db.execute(`UPDATE ${d.tabla} SET ${d.campos.map(c=>c+'=?').join(',')} WHERE ${d.id}=?${filtro}`,[...valores,id]).catch(error=>{throw traducirDuplicado(error);});
  },
  async eliminar(id) {
   const [r]=await db.execute(`DELETE FROM ${d.tabla} WHERE ${d.id}=?${filtro}`,[entero(id,'ID')]);
   if(!r.affectedRows) throw fallo('Registro no encontrado.',404);
  }
 };
};
