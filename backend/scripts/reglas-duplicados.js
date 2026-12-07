'use strict';
// SQL fijo. Los valores del usuario nunca se interpolan en estas expresiones.
const texto = campo => "LOWER(TRIM(COALESCE(`"+campo+"`,'')))";
const telefono = campo => [' ', '-', '(', ')', '+', '.', '\t', '\r', '\n']
  .reduce((sql, caracter) => "REPLACE("+sql+",CHAR("+caracter.charCodeAt(0)+"),'')", texto(campo));
const huella = campos => "SHA2(CONCAT_WS('|',"+
  campos.map(c => "HEX("+ (c === 'telefono' ? telefono(c) : texto(c)) +")").join(',')+"),256)";
const clave = (nombre, expresion, mensaje) => ({nombre, columna: nombre.replace('uq_ng_', 'ng_'), expresion, mensaje});
const contacto = (campo, expresion = texto(campo)) => "NULLIF("+expresion+",'')";
const vendedor = expresion => "CASE WHEN rol='VENDEDOR' THEN "+expresion+" ELSE NULL END";

module.exports = [
  {tabla:'usuarios', id:'id_usuario', campos:['nombre','apellido','telefono','email','rol'], claves:[
    clave('uq_ng_vendedor_email', vendedor(contacto('email')), 'Ya existe un vendedor con ese correo electrónico.'),
    clave('uq_ng_vendedor_telefono', vendedor(contacto('telefono', telefono('telefono'))), 'Ya existe un vendedor con ese teléfono.'),
    // La misma persona se reutiliza aunque cambie su sucursal o su usuario de acceso.
    clave('uq_ng_vendedor_datos', vendedor(huella(['nombre','apellido','telefono','email'])), 'Ya existe un vendedor con esos datos.')
  ]},
  {tabla:'clientes', id:'id_cliente', campos:['nombre','nit','direccion','telefono','email'], claves:[
    clave('uq_ng_cliente_datos', huella(['nombre','nit','direccion','telefono','email']), 'Ya existe un cliente con esos datos.'),
    clave('uq_ng_cliente_contacto', "CASE WHEN "+contacto('email')+" IS NOT NULL AND "+contacto('telefono',telefono('telefono'))+" IS NOT NULL THEN "+huella(['email','telefono'])+" ELSE NULL END", 'Ya existe un cliente con ese correo y teléfono.'),
    clave('uq_ng_cliente_nit', "CASE WHEN REPLACE("+texto('nit')+",'/','') IN ('','cf') THEN NULL ELSE NULLIF(REPLACE(REPLACE("+texto('nit')+",'-',''),' ',''),'') END", 'Ya existe un cliente con ese NIT.')
  ]},
  {tabla:'productos', id:'id_producto', campos:['nombre','codigo_barras','descripcion','id_categoria'], claves:[
    clave('uq_ng_producto_codigo', contacto('codigo_barras'), 'Ya existe un producto con ese código de barras.'),
    clave('uq_ng_producto_datos', huella(['nombre','descripcion','id_categoria']), 'Ya existe ese producto en la misma categoría. Modifica el producto existente.')
  ]},
  {tabla:'sucursales', id:'id_sucursal', campos:['nombre','direccion','telefono','departamento','municipio'], claves:[
    clave('uq_ng_sucursal_datos', huella(['nombre','direccion','telefono','departamento','municipio']), 'Ya existe una sucursal con esos datos.')
  ]},
  {tabla:'categorias', id:'id_categoria', campos:['nombre'], claves:[
    clave('uq_ng_categoria_nombre', contacto('nombre'), 'Ya existe una categoría con ese nombre.')
  ]}
];
