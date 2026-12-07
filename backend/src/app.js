const express=require('express');
const cors=require('cors');
const db=require('./config/db');
const app=express();
app.use(cors());app.use(express.json({limit:'200kb'}));
app.get('/',async(req,res)=>{await db.query('SELECT 1');res.json({ok:true,mensaje:'API POS y MySQL conectados.'});});
app.use('/api/login',require('./rutas/usuarioRoutes'));
app.use('/api/clientes',require('./rutas/clienteRoutes'));
app.use('/api/productos',require('./rutas/productoRoutes'));
app.use('/api/sucursales',require('./rutas/sucursalRoutes'));
app.use('/api/vendedores',require('./rutas/vendedorRoutes'));
app.use('/api/categorias',require('./rutas/categoriaRoutes'));
app.use('/api/ventas',require('./rutas/ventaRoutes'));
app.use((req,res)=>res.status(404).json({ok:false,mensaje:'Ruta no encontrada.'}));
app.use((err,req,res,next)=>{
 let status=err.status||500,mensaje=err.message;
 if(err.code==='ER_DUP_ENTRY'){status=409;mensaje='Ya existe un registro con ese código o usuario.';}
 else if(err.code==='ER_ROW_IS_REFERENCED_2'){status=409;mensaje='No se puede eliminar: tiene ventas o registros asociados.';}
 else if(err.code==='ER_NO_REFERENCED_ROW_2'){status=409;mensaje='El cliente, producto, vendedor, categoría o sucursal ya no existe.';}
 else if(['ER_LOCK_DEADLOCK','ER_LOCK_WAIT_TIMEOUT'].includes(err.code)){status=409;mensaje='Operación concurrente. Recargue e intente nuevamente.';}
 else if(status===500){console.error(err);mensaje='Error de base de datos. Revise la terminal de Node y ejecute la migración.';}
 res.status(status).json({ok:false,mensaje});
});
module.exports=app;
