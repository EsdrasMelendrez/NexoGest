const modelo=require('../modelo/usuarioModel');
exports.login=async(req,res)=>res.json({ok:true,data:await modelo.autenticar(req.body)});
