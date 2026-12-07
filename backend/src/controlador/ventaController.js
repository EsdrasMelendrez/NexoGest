const modelo=require('../modelo/ventaModel');
exports.listar=async(req,res)=>res.json({ok:true,data:await modelo.listar()});
exports.obtener=async(req,res)=>res.json({ok:true,data:await modelo.obtener(req.params.id)});
exports.crear=async(req,res)=>res.status(201).json({ok:true,data:await modelo.guardar(null,req.body),mensaje:'Venta registrada.'});
exports.actualizar=async(req,res)=>res.json({ok:true,data:await modelo.guardar(req.params.id,req.body),mensaje:'Venta actualizada.'});
exports.eliminar=async(req,res)=>res.json({ok:true,data:await modelo.guardar(req.params.id,{},true,req.query.version),mensaje:'Venta eliminada.'});
