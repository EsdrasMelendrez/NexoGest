const crearModelo=require('./catalogoBase');
module.exports=crearModelo('clientes',{tabla:'clientes',id:'id_cliente',campos:['nombre','nit','direccion','telefono','email'], limites:{nombre:150,nit:20,direccion:5000,telefono:20,email:100}});
