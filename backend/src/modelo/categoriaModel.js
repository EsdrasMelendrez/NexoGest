const crearModelo=require('./catalogoBase');
module.exports=crearModelo('categorias',{tabla:'categorias',id:'id_categoria',campos:['nombre','descripcion'],limites:{nombre:100,descripcion:5000}});
