'use strict';
const mensajes = {
  uq_ng_vendedor_email: 'Ya existe un vendedor con ese correo electrónico.',
  uq_ng_vendedor_telefono: 'Ya existe un vendedor con ese teléfono.',
  uq_ng_vendedor_datos: 'Ya existe un vendedor con esos datos.',
  uq_ng_cliente_datos: 'Ya existe un cliente con esos datos.',
  uq_ng_cliente_contacto: 'Ya existe un cliente con ese correo y teléfono.',
  uq_ng_cliente_nit: 'Ya existe un cliente con ese NIT.',
  uq_ng_producto_codigo: 'Ya existe un producto con ese código de barras.',
  uq_ng_producto_datos: 'Ya existe ese producto en la misma categoría. Modifica el producto existente.',
  uq_ng_sucursal_datos: 'Ya existe una sucursal con esos datos.',
  uq_ng_categoria_nombre: 'Ya existe una categoría con ese nombre.'
};
module.exports = function traducirDuplicado(error) {
  if (error.code !== 'ER_DUP_ENTRY') return error;
  // Leer solo el nombre de la restricción, no valores que pudieran coincidir con él.
  const nombre = String(error.sqlMessage || error.message).match(/for key ['`"]([^'`"]+)['`"]/i)?.[1]?.split('.').pop();
  const traducido = new Error(mensajes[nombre] || 'Ya existe un registro con ese código, usuario o datos. Revisa el registro existente.');
  traducido.status = 409;
  return traducido;
};
