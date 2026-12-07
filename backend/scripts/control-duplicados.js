'use strict';
const db = require('../src/config/db');
const reglas = require('./reglas-duplicados');
const crypto = require('node:crypto');

// Revisar primero evita añadir restricciones sobre datos que ya están duplicados.
async function revisar(conexion) {
  const problemas = [];
  for (const regla of reglas) {
    const [columnas] = await conexion.query('SHOW FULL COLUMNS FROM `'+regla.tabla+'`');
    const nombres = new Set(columnas.map(c => c.Field));
    const faltantes = [regla.id,...regla.campos].filter(c => !nombres.has(c));
    if (faltantes.length) throw new Error('Faltan columnas en '+regla.tabla+': '+faltantes.join(', ')+'. Actualiza primero el esquema de NexoGest.');
    for (const clave of regla.claves) {
      const sql = 'SELECT MIN(`'+regla.id+'`) AS primer_id, COUNT(*) AS cantidad, '+
        'GROUP_CONCAT(`'+regla.id+'` ORDER BY `'+regla.id+'`) AS ids '+
        'FROM `'+regla.tabla+'` WHERE ('+clave.expresion+') IS NOT NULL '+
        'GROUP BY CAST(('+clave.expresion+') AS BINARY) HAVING COUNT(*)>1';
      const [repetidos] = await conexion.query(sql);
      for (const grupo of repetidos) problemas.push({tabla:regla.tabla, regla:clave.nombre, ...grupo});
    }
  }
  return problemas;
}
async function aplicar(conexion) {
  const conflictos = await revisar(conexion);
  if (conflictos.length) return {conflictos,aplicado:false};
  for (const regla of reglas) {
    const [columnas] = await conexion.query('SHOW FULL COLUMNS FROM `'+regla.tabla+'`');
    const [indices] = await conexion.query('SHOW INDEX FROM `'+regla.tabla+'`');
    for (const clave of regla.claves) {
      const marca = 'ngdedup-v1:'+crypto.createHash('sha256').update(clave.expresion).digest('hex');
      const columna = columnas.find(c => c.Field===clave.columna);
      if (columna && (!/GENERATED/i.test(columna.Extra) || columna.Comment!==marca)) throw new Error('La columna '+clave.columna+' ya existe con otra definición. Revisar manualmente.');
      if (!columna) {
        await conexion.query('ALTER TABLE `'+regla.tabla+'` ADD COLUMN `'+clave.columna+
          '` VARCHAR(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin GENERATED ALWAYS AS ('+clave.expresion+') VIRTUAL COMMENT '+conexion.escape(marca));
      }
      const indice = indices.filter(i=>i.Key_name===clave.nombre);
      if (indice.length && (indice.length!==1 || Number(indice[0].Non_unique)!==0 || indice[0].Column_name!==clave.columna || indice[0].Sub_part!=null)) {
        throw new Error('El índice '+clave.nombre+' existe con otra definición. Revisar manualmente.');
      }
      if (!indice.length) {
        await conexion.query('ALTER TABLE `'+regla.tabla+'` ADD UNIQUE INDEX `'+clave.nombre+'` (`'+clave.columna+'`)');
      }
    }
  }
  return {conflictos:[],aplicado:true};
}
async function main() {
  const opcion=process.argv[2] || '--check';
  if (!['--check','--apply'].includes(opcion)) throw new Error('Usa --check o --apply.');
  const conexion=await db.getConnection();
  try {
    const [base]=await conexion.query('SELECT DATABASE() AS nombre, VERSION() AS version');
    console.log('Base seleccionada',base[0].nombre,'Servidor',base[0].version);
    const resultado=opcion==='--apply' ? await aplicar(conexion) : {conflictos:await revisar(conexion)};
    if (resultado.conflictos.length) {
      console.table(resultado.conflictos);
      console.log('Corrige esos registros desde la aplicación y repite la revisión. Si tienen ventas asociadas, revisa sus relaciones antes de fusionarlos.');
      process.exitCode=2;
    } else console.log(resultado.aplicado ? 'Restricciones instaladas. Puedes iniciar la API.' : 'Revisión completada. No hay conflictos con las reglas propuestas.');
  } finally { conexion.release(); await db.end(); }
}
if (require.main===module) main().catch(async error=>{
  console.error('No se completó la operación:',error.message);
  console.error('Una aplicación parcial se puede reanudar con --apply tras corregir el problema.');
  await db.end();process.exitCode=1;
});
module.exports={revisar,aplicar};
