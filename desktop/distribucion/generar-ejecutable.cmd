@echo off
setlocal
cd /d "%~dp0.."
set "NEXOGEST_JPACKAGE="
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\jpackage.exe" set "NEXOGEST_JPACKAGE=%JAVA_HOME%\bin\jpackage.exe"
if not defined NEXOGEST_JPACKAGE for /f "delims=" %%J in ('where jpackage.exe 2^>nul') do set "NEXOGEST_JPACKAGE=%%J"
if not defined NEXOGEST_JPACKAGE (
    echo No se encontro jpackage. Configura JAVA_HOME con la carpeta de tu JDK 21.
    echo Ejemplo: set "JAVA_HOME=C:\Program Files\Java\jdk-21.0.12"
    pause
    exit /b 1
)
if not exist "dist\NexoGest.jar" (
    echo Primero ejecuta Clean and Build en NetBeans.
    pause
    exit /b 1
)
if not exist "dist\lib\flatlaf-3.7.2.jar" (
    echo Falta FlatLaf en dist\lib. Ejecuta Clean and Build nuevamente.
    pause
    exit /b 1
)
set "NEXOGEST_DESTINO=salida\NexoGest-%RANDOM%-%RANDOM%"
echo Se empaquetara la ultima compilacion de dist\NexoGest.jar.
"%NEXOGEST_JPACKAGE%" --type app-image --name NexoGest --input dist --main-jar NexoGest.jar --main-class nexogest.NexoGest --dest "%NEXOGEST_DESTINO%" --app-version 1.0 --icon "distribucion\NexoGest.ico"
if errorlevel 1 (
    echo No se pudo generar el ejecutable. Revisa el mensaje anterior.
    pause
    exit /b 1
)
echo Ejecutable creado: %NEXOGEST_DESTINO%\NexoGest\NexoGest.exe
echo Conserva juntas las carpetas app, runtime y el archivo NexoGest.exe.
echo Crea el acceso directo desde este nuevo ejecutable.
pause
