CREATE DATABASE airport_registry;

USE airport_registry;
GO

IF OBJECT_ID(N'dbo.flights', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.flights (
        id INT IDENTITY(1, 1) PRIMARY KEY,
        flight_number NVARCHAR(12) NOT NULL,
        destination NVARCHAR(100) NOT NULL,
        departure_at DATETIME2(0) NOT NULL,
        gate NVARCHAR(10) NOT NULL,
        status NVARCHAR(30) NOT NULL
    );
END;
GO

SELECT * FROM dbo.flights;