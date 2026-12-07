const crearModelo=require('./catalogoBase');
module.exports=crearModelo('productos',{tabla:'productos',id:'id_producto',campos:['nombre','codigo_barras','descripcion','precio_venta','costo','stock','id_categoria'],limites:{nombre:150,codigo_barras:50,descripcion:5000}});
