const fallo = (mensaje, status=400) => Object.assign(new Error(mensaje), {status});
function texto(v, nombre, max, obligatorio=false) {
  if(v == null) v='';
  if(typeof v !== 'string') throw fallo(`${nombre}: se esperaba texto.`);
  v=v.trim();
  if((obligatorio && !v) || v.length>max) throw fallo(`${nombre}: obligatorio o longitud máxima ${max}.`);
  return v;
}
function entero(v, nombre, minimo=1) {
  if(!/^\d+$/.test(String(v)) || !Number.isSafeInteger(Number(v)) || Number(v)<minimo || Number(v)>2147483647)
    throw fallo(`${nombre}: número entero válido requerido.`);
  return Number(v);
}
function centavos(v, nombre='precio') {
  if(!/^\d{1,8}(\.\d{1,2})?$/.test(String(v))) throw fallo(`${nombre}: use un importe positivo con máximo 2 decimales.`);
  const [a,b='']=String(v).split('.'); return Number(a)*100+Number(b.padEnd(2,'0'));
}
function dinero(c) { if(!Number.isSafeInteger(c)||c<0||c>9999999999) throw fallo('Importe fuera de rango DECIMAL(10,2).'); return (c/100).toFixed(2); }
module.exports={fallo,texto,entero,centavos,dinero};
