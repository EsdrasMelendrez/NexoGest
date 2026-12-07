USE posdb;
-- Additional columns required by the current backend, as used in its integration test.
ALTER TABLE usuarios ADD apellido VARCHAR(100), ADD telefono VARCHAR(20), ADD email VARCHAR(100);
ALTER TABLE sucursales ADD departamento VARCHAR(100), ADD municipio VARCHAR(100);
ALTER TABLE ventas ADD version INT NOT NULL DEFAULT 1;
