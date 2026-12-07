const crypto=require('node:crypto');
const {promisify}=require('node:util');
const scrypt=promisify(crypto.scrypt);
async function hash(clave) {
 const sal=crypto.randomBytes(16).toString('hex');
 const derivada=await scrypt(clave,sal,64);
 return `scrypt$${sal}$${derivada.toString('hex')}`;
}
async function verificar(clave, guardada) {
 const [tipo,sal,hex]=String(guardada).split('$');
 if(tipo!=='scrypt'||!sal||!hex||hex.length!==128) return false;
 const a=Buffer.from(hex,'hex'), b=await scrypt(clave,sal,64);
 return a.length===b.length && crypto.timingSafeEqual(a,b);
}
module.exports={hash,verificar};
