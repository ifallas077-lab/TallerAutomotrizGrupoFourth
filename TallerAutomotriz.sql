IF DB_ID('TallerAutomotriz') IS NULL
    CREATE DATABASE TallerAutomotriz;
﻿/*
    BASE DE DATOS: TallerAutomotriz
    Proyecto: Taller Automotriz - Grupo CUATRO
*/

SET QUOTED_IDENTIFIER ON;
GO

IF DB_ID(N'TallerAutomotriz') IS NULL
    EXEC(N'CREATE DATABASE TallerAutomotriz;');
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
/* LOGIN Y USUARIO DE APLICACION
   Si ya existen, no se vuelven a crear.
*/
IF NOT EXISTS (
    SELECT 1 FROM sys.server_principals WHERE name = N'taller_app'
)
BEGIN
    CREATE LOGIN taller_app
        WITH PASSWORD = 'Taller#2026!', CHECK_POLICY = OFF;
END;
GO

USE TallerAutomotriz;
GO

IF NOT EXISTS (
    SELECT 1 FROM sys.database_principals WHERE name = N'taller_app'
)
BEGIN
    CREATE USER taller_app FOR LOGIN taller_app;
END;
GO

IF IS_ROLEMEMBER(N'db_datareader', N'taller_app') = 0
    ALTER ROLE db_datareader ADD MEMBER taller_app;
GO

IF IS_ROLEMEMBER(N'db_datawriter', N'taller_app') = 0
    ALTER ROLE db_datawriter ADD MEMBER taller_app;
GO

/* 1. CLIENTES */
IF OBJECT_ID(N'dbo.Clientes', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Clientes (
        Cedula        VARCHAR(20)  NOT NULL,
        Nombre        VARCHAR(100) NOT NULL,
        Telefono      VARCHAR(20)  NOT NULL,
        Correo        VARCHAR(100) NOT NULL,
        Direccion     VARCHAR(200) NOT NULL,
        FechaRegistro VARCHAR(10)  NOT NULL,
        Estado        BIT          NOT NULL CONSTRAINT DF_Clientes_Estado DEFAULT (1),
        CONSTRAINT PK_Clientes PRIMARY KEY (Cedula)
    );
END;
GO

BEGIN
IF NOT EXISTS (SELECT 1 FROM dbo.Clientes WHERE Cedula = '1-1111-1111')
    INSERT INTO dbo.Clientes
        (Cedula, Nombre, Telefono, Correo, Direccion, FechaRegistro, Estado)
    VALUES
        ('1-1111-1111', 'Ana Mora', '88881111', 'ana@mail.com','San Jose', '13/10/2026', 1);
IF NOT EXISTS (SELECT 1 FROM dbo.Clientes WHERE Cedula = '1-2222-2222')
    INSERT INTO dbo.Clientes
        (Cedula, Nombre, Telefono, Correo, Direccion, FechaRegistro, Estado)
    VALUES 
    ('1-2222-2222', 'Carlos Rodríguez', '88881234', 'carlos@gmail.com', 'Cartago', '09/12/2026', 1);
IF NOT EXISTS (SELECT 1 FROM dbo.Clientes WHERE Cedula = '1-3333-3333')
    INSERT INTO dbo.Clientes
        (Cedula, Nombre, Telefono, Correo, Direccion, FechaRegistro, Estado)
    VALUES
    ('1-3333-3333', 'María Fernández', '88885678','maria@gmail.com', 'Tejar', '09/12/2026', 1);
IF NOT EXISTS (SELECT 1 FROM dbo.Clientes WHERE Cedula = '1-4444-4444')
    INSERT INTO dbo.Clientes 
        (Cedula, Nombre, Telefono, Correo, Direccion, FechaRegistro, Estado)
    VALUES ('1-4444-4444', 'José Vargas', '88889999','jose@gmail.com', 'Tres Ríos', '09/12/2026', 1);
END;
GO

/* SE IMPRIME LA TABLA */
SELECT * FROM dbo.Clientes;


/* 2. MECANICOS */
IF OBJECT_ID(N'dbo.Mecanicos', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Mecanicos (
        Cedula       VARCHAR(20)  NOT NULL,
        Nombre       VARCHAR(100) NOT NULL,
        Especialidad VARCHAR(100) NOT NULL,
        Telefono     VARCHAR(20)  NOT NULL,
        Correo       VARCHAR(100) NOT NULL,
        Estado       BIT          NOT NULL CONSTRAINT DF_Mecanicos_Estado DEFAULT (1),
        CONSTRAINT PK_Mecanicos PRIMARY KEY (Cedula)
    );
END;
GO

BEGIN
IF NOT EXISTS (SELECT 1 FROM dbo.Mecanicos WHERE Cedula = '1-5555-5555')
    INSERT INTO dbo.Mecanicos
        (Cedula, Nombre, Especialidad, Telefono, Correo, Estado)
    VALUES
        ('1-5555-5555', 'Pedro Jimenez','Mecanica General', '88881661', 'pedro@mail.com',1);
IF NOT EXISTS (SELECT 1 FROM dbo.Mecanicos WHERE Cedula = '1-6666-6666')
    INSERT INTO dbo.Mecanicos
        (Cedula, Nombre,Especialidad, Telefono, Correo, Estado)
    VALUES 
        ('1-6666-6666', 'Luis Herrera','Electricidad', '88881236', 'luis@gmail.com', 1);
END;
GO
/* SE IMPRIME LA TABLA */
SELECT * FROM dbo.Mecanicos;

/* 3. USUARIOS */
IF OBJECT_ID(N'dbo.Usuarios', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Usuarios (
        Id            INT          NOT NULL,
        NombreUsuario VARCHAR(50)  NOT NULL,
        Contrasena    VARCHAR(255) NOT NULL,
        Rol           VARCHAR(30)  NOT NULL,
        Activo        BIT          NOT NULL CONSTRAINT DF_Usuarios_Activo DEFAULT (1),
        CONSTRAINT PK_Usuarios PRIMARY KEY (Id),
        CONSTRAINT UQ_Usuarios_NombreUsuario UNIQUE (NombreUsuario)
    );
END;
GO
BEGIN
    IF NOT EXISTS (SELECT 1 FROM dbo.Usuarios WHERE Id = 1)
        INSERT INTO dbo.Usuarios
            (Id, NombreUsuario, Contrasena, Rol, Activo)
        VALUES
            (1, 'admin', 'Admin2026', 'Administrador', 1);

    IF NOT EXISTS (SELECT 1 FROM dbo.Usuarios WHERE Id = 2)
        INSERT INTO dbo.Usuarios
            (Id, NombreUsuario, Contrasena, Rol, Activo)
        VALUES
            (2, 'recepcion', 'Recepcion2026', 'Recepcionista', 1);
END;
GO

/* SE IMPRIME LA TABLA */
SELECT * FROM dbo.Usuarios;

/* 4. VEHICULOS */
IF OBJECT_ID(N'dbo.Vehiculos', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Vehiculos (
        Placa              VARCHAR(20) NOT NULL,
        Marca              VARCHAR(50) NOT NULL,
        Modelo             VARCHAR(50) NOT NULL,
        Anio               INT         NOT NULL,
        Kilometraje        DECIMAL(12,2) NOT NULL,
        Tipo               VARCHAR(50) NOT NULL,
        Estado             BIT         NOT NULL CONSTRAINT DF_Vehiculos_Estado DEFAULT (1),
        CedulaPropietario  VARCHAR(20) NULL,
        CONSTRAINT PK_Vehiculos PRIMARY KEY (Placa),
        CONSTRAINT FK_Vehiculos_Clientes
            FOREIGN KEY (CedulaPropietario) REFERENCES dbo.Clientes(Cedula),
        CONSTRAINT CK_Vehiculos_Anio CHECK (Anio >= 1900),
        CONSTRAINT CK_Vehiculos_Kilometraje CHECK (Kilometraje >= 0)
    );
END;
GO

BEGIN
    IF NOT EXISTS (SELECT 1 FROM dbo.Vehiculos WHERE Placa = 'ABC123')
        INSERT INTO dbo.Vehiculos
            (Placa, Marca, Modelo, Anio, Kilometraje, Tipo, Estado, CedulaPropietario)
        VALUES
            ('ABC123', 'Toyota', 'Corolla', 2020, 45000, 'Automovil', 1, '1-2222-2222');
    IF NOT EXISTS (SELECT 1 FROM dbo.Vehiculos WHERE Placa = 'XYZ456')
        INSERT INTO dbo.Vehiculos
            (Placa, Marca, Modelo, Anio, Kilometraje, Tipo, Estado, CedulaPropietario)
        VALUES
            ('XYZ456', 'Hyundai', 'Tucson', 2022, 28000, 'SUV', 1, '1-3333-3333');
    IF NOT EXISTS (SELECT 1 FROM dbo.Vehiculos WHERE Placa = 'DEF789')
        INSERT INTO dbo.Vehiculos
            (Placa, Marca, Modelo, Anio, Kilometraje, Tipo, Estado, CedulaPropietario)
        VALUES
            ('DEF789', 'Honda', 'Civic', 2019, 62000, 'Automovil', 1, '1-4444-4444');
END;
GO

/* SE IMPRIME LA TABLA */
SELECT * FROM dbo.Vehiculos;

/* 5. REPUESTOS */
IF OBJECT_ID(N'dbo.Repuestos', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Repuestos (
        Codigo      INT           NOT NULL,
        Nombre      VARCHAR(100)  NOT NULL,
        Descripcion VARCHAR(250)  NOT NULL,
        Precio      DECIMAL(12,2) NOT NULL,
        Cantidad    INT           NOT NULL,
        Estado      BIT           NOT NULL CONSTRAINT DF_Repuestos_Estado DEFAULT (1),
        CONSTRAINT PK_Repuestos PRIMARY KEY (Codigo),
        CONSTRAINT CK_Repuestos_Precio CHECK (Precio >= 0),
        CONSTRAINT CK_Repuestos_Cantidad CHECK (Cantidad >= 0)
    );
END;
GO
BEGIN
    IF NOT EXISTS (SELECT 1 FROM dbo.Repuestos WHERE Codigo = 101)
        INSERT INTO dbo.Repuestos
            (Codigo, Nombre, Descripcion, Precio, Cantidad, Estado)
        VALUES
            (101, 'Filtro de aceite', 'Filtro para motor', 4500, 15, 1);

    IF NOT EXISTS (SELECT 1 FROM dbo.Repuestos WHERE Codigo = 102)
        INSERT INTO dbo.Repuestos
            (Codigo, Nombre, Descripcion, Precio, Cantidad, Estado)
        VALUES
            (102, 'Bujias', 'Juego de bujias', 8500, 20, 1);

    IF NOT EXISTS (SELECT 1 FROM dbo.Repuestos WHERE Codigo = 103)
        INSERT INTO dbo.Repuestos
            (Codigo, Nombre, Descripcion, Precio, Cantidad, Estado)
        VALUES
            (103, 'Pastillas de freno', 'Pastillas delanteras', 18000, 8, 1);

    IF NOT EXISTS (SELECT 1 FROM dbo.Repuestos WHERE Codigo = 104)
        INSERT INTO dbo.Repuestos
            (Codigo, Nombre, Descripcion, Precio, Cantidad, Estado)
        VALUES
            (104, 'Aceite 10W-40', 'Aceite para motor', 6500, 30, 1);
END;
GO
/* SE IMPRIME LA TABLA */
SELECT * FROM dbo.Repuestos;


/* 6. SERVICIOS */
IF OBJECT_ID(N'dbo.Servicios', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Servicios (
        Codigo           INT           NOT NULL,
        Nombre           VARCHAR(100)  NOT NULL,
        Descripcion      VARCHAR(250)  NOT NULL,
        Precio           DECIMAL(12,2) NOT NULL,
        Fecha            VARCHAR(10)   NOT NULL,
        Completado       BIT           NOT NULL CONSTRAINT DF_Servicios_Completado DEFAULT (0),
        Placa             VARCHAR(20)  NULL,
        CedulaMecanico   VARCHAR(20)   NULL,
        DuracionEstimada INT           NOT NULL,
        Estado           BIT           NOT NULL CONSTRAINT DF_Servicios_Estado DEFAULT (1),
        CONSTRAINT PK_Servicios PRIMARY KEY (Codigo),
        CONSTRAINT FK_Servicios_Vehiculos
            FOREIGN KEY (Placa) REFERENCES dbo.Vehiculos(Placa),
        CONSTRAINT FK_Servicios_Mecanicos
            FOREIGN KEY (CedulaMecanico) REFERENCES dbo.Mecanicos(Cedula),
        CONSTRAINT CK_Servicios_Precio CHECK (Precio >= 0),
        CONSTRAINT CK_Servicios_Duracion CHECK (DuracionEstimada >= 0)
    );
END;
GO
BEGIN
    IF NOT EXISTS (SELECT 1 FROM dbo.Servicios WHERE Codigo = 201)
        INSERT INTO dbo.Servicios
            (Codigo, Nombre, Descripcion, Precio, Fecha, Completado,
             Placa, CedulaMecanico, DuracionEstimada, Estado)
        VALUES
            (201, 'Cambio de aceite', 'Cambio de aceite y filtro',
             15000, '09/12/2026', 0, 'ABC123',
             '1-5555-5555', 45, 1);

    IF NOT EXISTS (SELECT 1 FROM dbo.Servicios WHERE Codigo = 202)
        INSERT INTO dbo.Servicios
            (Codigo, Nombre, Descripcion, Precio, Fecha, Completado,
             Placa, CedulaMecanico, DuracionEstimada, Estado)
        VALUES
            (202, 'Revision de frenos', 'Inspeccion del sistema de frenos',
             12000, '09/12/2026', 0, 'XYZ456',
             '1-6666-6666', 60, 1);

    IF NOT EXISTS (SELECT 1 FROM dbo.Servicios WHERE Codigo = 203)
        INSERT INTO dbo.Servicios
            (Codigo, Nombre, Descripcion, Precio, Fecha, Completado,
             Placa, CedulaMecanico, DuracionEstimada, Estado)
        VALUES
            (203, 'Diagnostico electrico', 'Revision del sistema electrico',
             10000, '09/12/2026', 0, 'DEF789',
             '1-6666-6666', 90, 1);

    IF NOT EXISTS (SELECT 1 FROM dbo.Servicios WHERE Codigo = 204)
        INSERT INTO dbo.Servicios
            (Codigo, Nombre, Descripcion, Precio, Fecha, Completado,
             Placa, CedulaMecanico, DuracionEstimada, Estado)
        VALUES
            (204, 'Alineamiento', 'Alineamiento de direccion',
             18000, '09/12/2026', 0, 'ABC123',
             '1-5555-5555', 50, 1);
END;
GO
/* SE IMPRIME LA TABLA */
SELECT * FROM dbo.Servicios;

/* 7. CITAS */
IF OBJECT_ID(N'dbo.Citas', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Citas (
        Codigo             INT          NOT NULL,
        Fecha              VARCHAR(10)  NOT NULL,
        Hora               VARCHAR(10)  NOT NULL,
        Motivo             VARCHAR(250) NOT NULL,
        Estado             VARCHAR(30)  NOT NULL,
        CedulaCliente      VARCHAR(20)  NOT NULL,
        Placa              VARCHAR(20)  NOT NULL,
        IdUsuarioRegistro  INT          NULL,
        CONSTRAINT PK_Citas PRIMARY KEY (Codigo),
        CONSTRAINT FK_Citas_Clientes
            FOREIGN KEY (CedulaCliente) REFERENCES dbo.Clientes(Cedula),
        CONSTRAINT FK_Citas_Vehiculos
            FOREIGN KEY (Placa) REFERENCES dbo.Vehiculos(Placa),
        CONSTRAINT FK_Citas_Usuarios
            FOREIGN KEY (IdUsuarioRegistro) REFERENCES dbo.Usuarios(Id)
    );
END;
GO

BEGIN

    IF NOT EXISTS (SELECT 1 FROM dbo.Citas WHERE Codigo = 301)
        INSERT INTO dbo.Citas
        (Codigo, Fecha, Hora, Motivo, Estado,
         CedulaCliente, Placa, IdUsuarioRegistro)
        VALUES
        (301, '2026-12-10', '08:00', 'Cambio de aceite',
         'Programada', '1-2222-2222', 'ABC123', 1);

    IF NOT EXISTS (SELECT 1 FROM dbo.Citas WHERE Codigo = 302)
        INSERT INTO dbo.Citas
        (Codigo, Fecha, Hora, Motivo, Estado,
         CedulaCliente, Placa, IdUsuarioRegistro)
        VALUES
        (302, '2026-12-10', '10:00', 'Revisión de frenos',
         'Confirmada', '1-3333-3333', 'XYZ456', 2);

    IF NOT EXISTS (SELECT 1 FROM dbo.Citas WHERE Codigo = 303)
        INSERT INTO dbo.Citas
        (Codigo, Fecha, Hora, Motivo, Estado,
         CedulaCliente, Placa, IdUsuarioRegistro)
        VALUES
        (303, '2026-12-11', '09:00', 'Diagnóstico eléctrico',
         'Pendiente', '1-4444-4444', 'DEF789', 1);

    IF NOT EXISTS (SELECT 1 FROM dbo.Citas WHERE Codigo = 304)
        INSERT INTO dbo.Citas
        (Codigo, Fecha, Hora, Motivo, Estado,
         CedulaCliente, Placa, IdUsuarioRegistro)
        VALUES
        (304, '2026-12-12', '14:00', 'Mantenimiento general',
         'Programada', '1-2222-2222', 'ABC123', 2);

END;
GO
/* SE IMPRIME LA TABLA */
SELECT * FROM dbo.Citas;

/* 8. ORDENES DE SERVICIO */
IF OBJECT_ID(N'dbo.OrdenesServicio', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.OrdenesServicio (
        Codigo          INT           NOT NULL,
        CedulaCliente   VARCHAR(20)   NOT NULL,
        Placa           VARCHAR(20)   NOT NULL,
        CedulaMecanico  VARCHAR(20)   NOT NULL,
        FechaRecepcion  VARCHAR(10)   NOT NULL,
        Observaciones   VARCHAR(500)  NULL,
        Estado          VARCHAR(30)   NOT NULL,
        Total           DECIMAL(12,2) NOT NULL CONSTRAINT DF_OrdenesServicio_Total DEFAULT (0),
        CONSTRAINT PK_OrdenesServicio PRIMARY KEY (Codigo),
        CONSTRAINT FK_OrdenesServicio_Clientes
            FOREIGN KEY (CedulaCliente) REFERENCES dbo.Clientes(Cedula),
        CONSTRAINT FK_OrdenesServicio_Vehiculos
            FOREIGN KEY (Placa) REFERENCES dbo.Vehiculos(Placa),
        CONSTRAINT FK_OrdenesServicio_Mecanicos
            FOREIGN KEY (CedulaMecanico) REFERENCES dbo.Mecanicos(Cedula),
        CONSTRAINT CK_OrdenesServicio_Total CHECK (Total >= 0)
    );
END;
GO
BEGIN

    IF NOT EXISTS (SELECT 1 FROM dbo.OrdenesServicio WHERE Codigo = 401)
        INSERT INTO dbo.OrdenesServicio
        (Codigo, CedulaCliente, Placa, CedulaMecanico,
         FechaRecepcion, Observaciones, Estado, Total)
        VALUES
        (401, '1-2222-2222', 'ABC123', '1-5555-5555',
         '2026-12-08', 'Mantenimiento y cambio de aceite',
         'En proceso', 29000);

    IF NOT EXISTS (SELECT 1 FROM dbo.OrdenesServicio WHERE Codigo = 402)
        INSERT INTO dbo.OrdenesServicio
        (Codigo, CedulaCliente, Placa, CedulaMecanico,
         FechaRecepcion, Observaciones, Estado, Total)
        VALUES
        (402, '1-3333-3333', 'XYZ456', '1-5555-5555',
         '2026-12-08', 'Revisión del sistema de frenos',
         'Pendiente', 43000);

    IF NOT EXISTS (SELECT 1 FROM dbo.OrdenesServicio WHERE Codigo = 403)
        INSERT INTO dbo.OrdenesServicio
        (Codigo, CedulaCliente, Placa, CedulaMecanico,
         FechaRecepcion, Observaciones, Estado, Total)
        VALUES
        (403, '1-4444-4444', 'DEF789', '1-6666-6666',
         '2026-12-09', 'Diagnóstico eléctrico',
         'En proceso', 23500);

END;
GO
/* SE IMPRIME LA TABLA */
SELECT * FROM dbo.OrdenesServicio;

/* 9. DETALLE DE SERVICIOS POR ORDEN */
IF OBJECT_ID(N'dbo.DetalleOrdenServicios', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.DetalleOrdenServicios (
        CodigoOrden   INT NOT NULL,
        CodigoServicio INT NOT NULL,
        CONSTRAINT PK_DetalleOrdenServicios
            PRIMARY KEY (CodigoOrden, CodigoServicio),
        CONSTRAINT FK_DetalleOrdenServicios_Ordenes
            FOREIGN KEY (CodigoOrden) REFERENCES dbo.OrdenesServicio(Codigo),
        CONSTRAINT FK_DetalleOrdenServicios_Servicios
            FOREIGN KEY (CodigoServicio) REFERENCES dbo.Servicios(Codigo)
    );
END;
GO
BEGIN

    IF NOT EXISTS (
        SELECT 1 FROM dbo.DetalleOrdenServicios
        WHERE CodigoOrden = 401 AND CodigoServicio = 201
    )
        INSERT INTO dbo.DetalleOrdenServicios
        (CodigoOrden, CodigoServicio)
        VALUES (401, 201);

    IF NOT EXISTS (
        SELECT 1 FROM dbo.DetalleOrdenServicios
        WHERE CodigoOrden = 402 AND CodigoServicio = 202
    )
        INSERT INTO dbo.DetalleOrdenServicios
        (CodigoOrden, CodigoServicio)
        VALUES (402, 202);

    IF NOT EXISTS (
        SELECT 1 FROM dbo.DetalleOrdenServicios
        WHERE CodigoOrden = 403 AND CodigoServicio = 203
    )
        INSERT INTO dbo.DetalleOrdenServicios
        (CodigoOrden, CodigoServicio)
        VALUES (403, 203);

END;
GO

/* SE IMPRIME LA TABLA */
SELECT * FROM dbo.DetalleOrdenServicios;

/* 10. DETALLE DE REPUESTOS POR ORDEN */
IF OBJECT_ID(N'dbo.DetalleOrdenRepuestos', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.DetalleOrdenRepuestos (
        CodigoOrden   INT NOT NULL,
        CodigoRepuesto INT NOT NULL,
        Cantidad      INT NOT NULL,
        PrecioUnitario DECIMAL(12,2) NOT NULL,
        CONSTRAINT PK_DetalleOrdenRepuestos
            PRIMARY KEY (CodigoOrden, CodigoRepuesto),
        CONSTRAINT FK_DetalleOrdenRepuestos_Ordenes
            FOREIGN KEY (CodigoOrden) REFERENCES dbo.OrdenesServicio(Codigo),
        CONSTRAINT FK_DetalleOrdenRepuestos_Repuestos
            FOREIGN KEY (CodigoRepuesto) REFERENCES dbo.Repuestos(Codigo),
        CONSTRAINT CK_DetalleOrdenRepuestos_Cantidad CHECK (Cantidad > 0),
        CONSTRAINT CK_DetalleOrdenRepuestos_Precio CHECK (PrecioUnitario >= 0)
    );
END;
GO
BEGIN

    IF NOT EXISTS (
        SELECT 1 FROM dbo.DetalleOrdenRepuestos
        WHERE CodigoOrden = 401 AND CodigoRepuesto = 101
    )
        INSERT INTO dbo.DetalleOrdenRepuestos
        (CodigoOrden, CodigoRepuesto, Cantidad, PrecioUnitario)
        VALUES (401, 101, 1, 4500);

    IF NOT EXISTS (
        SELECT 1 FROM dbo.DetalleOrdenRepuestos
        WHERE CodigoOrden = 401 AND CodigoRepuesto = 104
    )
        INSERT INTO dbo.DetalleOrdenRepuestos
        (CodigoOrden, CodigoRepuesto, Cantidad, PrecioUnitario)
        VALUES (401, 104, 1, 6500);

    IF NOT EXISTS (
        SELECT 1 FROM dbo.DetalleOrdenRepuestos
        WHERE CodigoOrden = 402 AND CodigoRepuesto = 103
    )
        INSERT INTO dbo.DetalleOrdenRepuestos
        (CodigoOrden, CodigoRepuesto, Cantidad, PrecioUnitario)
        VALUES (402, 103, 1, 18000);

    IF NOT EXISTS (
        SELECT 1 FROM dbo.DetalleOrdenRepuestos
        WHERE CodigoOrden = 403 AND CodigoRepuesto = 102
    )
        INSERT INTO dbo.DetalleOrdenRepuestos
        (CodigoOrden, CodigoRepuesto, Cantidad, PrecioUnitario)
        VALUES (403, 102, 1, 8500);

END;
GO

/* SE IMPRIME LA TABLA */
SELECT * FROM dbo.DetalleOrdenRepuestos;


/* 11. PAGOS */
IF OBJECT_ID(N'dbo.Pagos', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Pagos (
        Codigo            INT           NOT NULL,
        CodigoOrden       INT           NOT NULL,
        Fecha             VARCHAR(10)   NOT NULL,
        Monto             DECIMAL(12,2) NOT NULL,
        MetodoPago        VARCHAR(40)   NOT NULL,
        IdUsuarioRegistro INT           NULL,
        CONSTRAINT PK_Pagos PRIMARY KEY (Codigo),
        CONSTRAINT FK_Pagos_OrdenesServicio
            FOREIGN KEY (CodigoOrden) REFERENCES dbo.OrdenesServicio(Codigo),
        CONSTRAINT FK_Pagos_Usuarios
            FOREIGN KEY (IdUsuarioRegistro) REFERENCES dbo.Usuarios(Id),
        CONSTRAINT CK_Pagos_Monto CHECK (Monto > 0)
    );
END;
GO
BEGIN

    IF NOT EXISTS (SELECT 1 FROM dbo.Pagos WHERE Codigo = 501)
        INSERT INTO dbo.Pagos
        (Codigo, CodigoOrden, Fecha, Monto,
         MetodoPago, IdUsuarioRegistro)
        VALUES
        (501, 401, '2026-12-09', 29000, 'Efectivo', 1);

    IF NOT EXISTS (SELECT 1 FROM dbo.Pagos WHERE Codigo = 502)
        INSERT INTO dbo.Pagos
        (Codigo, CodigoOrden, Fecha, Monto,
         MetodoPago, IdUsuarioRegistro)
        VALUES
        (502, 402, '2026-12-09', 20000, 'Tarjeta', 2);

    IF NOT EXISTS (SELECT 1 FROM dbo.Pagos WHERE Codigo = 503)
        INSERT INTO dbo.Pagos
        (Codigo, CodigoOrden, Fecha, Monto,
         MetodoPago, IdUsuarioRegistro)
        VALUES
        (503, 403, '2026-12-09', 23500, 'Transferencia', 1);

END;
GO

SELECT * FROM dbo.Pagos;

/* CONSULTA FINAL: tablas creadas
SELECT TABLE_SCHEMA, TABLE_NAME
FROM INFORMATION_SCHEMA.TABLES
WHERE TABLE_TYPE = 'BASE TABLE'
ORDER BY TABLE_NAME;
GO*/
