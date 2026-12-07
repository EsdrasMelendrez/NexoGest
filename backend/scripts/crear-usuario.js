require('dotenv').config();
const db=require('../src/config/db');
const {hash}=require('../src/seguridad');
// Configura temporalmente POS_USUARIO y POS_CLAVE en la terminal.
(async()=>{
 try {
  const usuario=process.env.POS_USUARIO,clave=process.env.POS_CLAVE;
  if(!usuario||!clave||clave.length<8) throw Error('Configure POS_USUARIO y POS_CLAVE (mínimo 8 caracteres).');
  const [existe]=await db.execute('SELECT id_usuario FROM usuarios WHERE usuario=?',[usuario]);
  if(existe.length) throw Error('El usuario ya existe; no se sobrescribió su contraseña.');
  await db.execute("INSERT INTO usuarios (nombre,usuario,password_hash,rol) VALUES (?,?,?,'ADMINISTRADOR')",[usuario,usuario,await hash(clave)]);
  console.log('Administrador creado. Puede iniciar sesión en Java.');
 } catch(e) {console.error(e.message);process.exitCode=1;} finally {await db.end();}
})();
