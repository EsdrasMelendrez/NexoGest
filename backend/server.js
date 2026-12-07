
require('dotenv').config();

const db = require('./src/config/db');
const app = require('./src/app');

const port = Number(process.env.PORT || 3010);
const host = '0.0.0.0';

// Verificar conexión con MySQL antes de iniciar la API
db.query('SELECT 1')
    .then(() => {
        app.listen(port, host, () => {
            console.log('Conexión a MySQL exitosa');
            console.log(`API local: http://localhost:${port}`);
            console.log(`API para Android: http://<LAN-IP>:${port}/api`);
        });
    })
    .catch(err => {
        console.error('No se pudo conectar a MySQL:', err.message);
        process.exit(1);
    });
