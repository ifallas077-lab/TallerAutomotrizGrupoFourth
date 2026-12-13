IF DB_ID('TallerAutomotriz') IS NULL
    CREATE DATABASE TallerAutomotriz;
GO

USE TallerAutomotriz;
GO

IF NOT EXISTS (SELECT 1 FROM sys.server_principals WHERE name = 'taller_app')
    CREATE LOGIN taller_app WITH PASSWORD = 'Taller#2026!', CHECK_POLICY = OFF;
GO

IF NOT EXISTS (SELECT 1 FROM sys.database_principals WHERE name = 'taller_app')
    CREATE USER taller_app FOR LOGIN taller_app;
GO

ALTER ROLE db_datareader ADD MEMBER taller_app;
ALTER ROLE db_datawriter ADD MEMBER taller_app;
GO

IF OBJECT_ID('dbo.Clientes', 'U') IS NULL
CREATE TABLE dbo.Clientes (
    Cedula         VARCHAR(20)   NOT NULL PRIMARY KEY,
    Nombre         VARCHAR(100)  NOT NULL,
    Telefono       VARCHAR(20)   NOT NULL,
    Correo         VARCHAR(100)  NOT NULL,
    Direccion      VARCHAR(200)  NOT NULL,
    FechaRegistro  VARCHAR(10)   NOT NULL,
    Estado         BIT           NOT NULL DEFAULT 1
);
GO

INSERT INTO dbo.Clientes (Cedula, Nombre, Telefono, Correo, Direccion, FechaRegistro, Estado)
SELECT '1-1111-1111', 'Ana Mora', '88881111', 'ana@mail.com', 'San Jose', '13/10/2026', 1
WHERE NOT EXISTS (SELECT 1 FROM dbo.Clientes WHERE Cedula = '1-1111-1111');
GO
