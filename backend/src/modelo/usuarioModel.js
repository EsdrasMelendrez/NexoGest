const db=require('../config/db');
const {verificar}=require('../seguridad');
const {texto,fallo}=require('../validacion');
exports.autenticar=async(body)=>{
 const usuario=texto(body.usuario,'Usuario',50,true),clave=texto(body.clave,'Clave',128,true);
 const [filas]=await db.execute('SELECT * FROM usuarios WHERE usuario=?',[usuario]);
 if(!filas.length||!await verificar(clave,filas[0].password_hash))throw fallo('Usuario o contraseña incorrectos.',401);
 const {password_hash,...datos}=filas[0];return datos;
};
