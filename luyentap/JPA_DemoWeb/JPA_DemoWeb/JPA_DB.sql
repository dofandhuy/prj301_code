USE master
GO

CREATE DATABASE StudentDB;
GO

USE StudentDB;
GO

CREATE TABLE Student (
    id INT PRIMARY KEY IDENTITY,
    name NVARCHAR(100),
    age INT NOT NULL
);
GO

INSERT INTO Student (name, age) VALUES 
('Nguyen Van A', 21),
('Tran Thi B', 20)