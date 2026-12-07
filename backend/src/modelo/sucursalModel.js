const crearModelo=require('./catalogoBase');
module.exports=crearModelo('sucursales',{tabla:'sucursales',id:'id_sucursal',campos:['nombre','direccion','telefono','departamento','municipio'],limites:{nombre:100,direccion:5000,telefono:20,departamento:100,municipio:100}});
