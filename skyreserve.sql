CREATE DATABASE skyreserve; 
USE skyreserve; 
CREATE TABLE flight (flight_number VARCHAR(10) PRIMARY KEY, airline_name VARCHAR(50), source VARCHAR(30), destination VARCHAR(30), price DECIMAL(10,2)); 
INSERT INTO flight VALUES ('SR101','SkyReserve Airways','Mumbai','Delhi',4500), ('SR102','SkyReserve Airways','Delhi','Goa',5200); 
INSERT INTO flight (flight_number, source, destination) VALUES ('SR103','Pune','Chennai'); 
SELECT * FROM flight; 
SELECT * FROM flight WHERE flight_number = 'SR101'; 
