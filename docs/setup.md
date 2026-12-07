# Local setup / Ejecución local

1. Install MySQL 8, Node.js 22, JDK 21, NetBeans (Ant) and Android Studio compatible with the supplied Gradle 9.6.0, AGP 9.4.1 and SDK 37 configuration. / Instala estas herramientas en versiones compatibles.
2. In MySQL Workbench, run `database/schema.sql` and then `database/02-migration.sql` once on a fresh database. / Ejecuta ambos scripts una sola vez sobre una base nueva. Create a dedicated MySQL account with access to `posdb`; the duplicate-control migration also needs ALTER and INDEX privileges. / Crea un usuario dedicado con los permisos correspondientes.
3. Open PowerShell in `backend/` and run:

```powershell
Copy-Item .env.example .env
npm ci
```

Edit `.env` with your own database credentials. / Edita `.env` con tus credenciales locales; no lo publiques.

```powershell
node scripts/control-duplicados.js --check
node scripts/control-duplicados.js --apply
$env:POS_USUARIO = Read-Host 'Admin username'
$env:POS_CLAVE = Read-Host 'Temporary local test password'
npm run crear-usuario
Remove-Item Env:POS_CLAVE
Remove-Item Env:POS_USUARIO
npm test
npm start
```

Use a unique test password of at least eight characters. / Usa una contraseña de prueba única de al menos ocho caracteres. API: `http://localhost:3010` (health check / comprobación), base path `/api`.

4. Open `desktop/` as an existing NetBeans project and run with JDK 21. Default API URL: `http://localhost:3010/api`. / Abre el proyecto existente y ejecútalo.
5. Open `mobile/` in Android Studio, sync Gradle and run the debug variant. Default emulator URL: `http://10.0.2.2:3010/api`. For a physical device on a trusted local network, replace the URL in `app/src/main/java/com/example/app_movil_04/Conexion.kt` with the computer's LAN address and rebuild debug. / Para un teléfono físico, cambia esa URL por la IP local del equipo y recompila en modo debug. Do not expose the port publicly. / No expongas el puerto a Internet.

## Notes / Notas

- The additional migration comes from the existing backend integration test and is needed for columns absent from the original schema. It has not been tested against MySQL here. / Migración extraída de la prueba de integración existente, aún no verificada aquí contra MySQL.
- Use a fresh database; the scripts are not intended to be rerun on existing data. / Usa una base nueva.
- No production deployment, real customer data or credentials are included. / No incluye despliegue productivo ni datos reales.
