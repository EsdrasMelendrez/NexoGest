const crearModelo=require('./catalogoBase');
module.exports=crearModelo('vendedores',{tabla:'usuarios',id:'id_usuario',campos:['nombre','apellido','telefono','email','usuario','password_hash','rol','id_sucursal'],limites:{nombre:100,apellido:100,telefono:20,email:100,usuario:50}});
