const modelo=require('../modelo/categoriaModel');

exports.listar=async(req,res)=>{const data=await modelo.listar(req.query.nombre);res.json({ok:true,total:data.length,data});};
exports.obtener=async(req,res)=>res.json({ok:true,data:await modelo.obtener(req.params.id)});
exports.crear=async(req,res)=>res.status(201).json({ok:true,data:await modelo.crear(req.body),mensaje:'Registro creado.'});
exports.actualizar=async(req,res)=>{await modelo.actualizar(req.params.id,req.body);res.json({ok:true,mensaje:'Registro actualizado.'});};
exports.eliminar=async(req,res)=>{await modelo.eliminar(req.params.id);res.json({ok:true,mensaje:'Registro eliminado.'});};
