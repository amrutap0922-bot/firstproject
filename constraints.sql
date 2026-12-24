CREATE DATABASE skyreserve_constraints;
USE skyreserve_constraints;

CREATE TABLE flight (
    flight_id    INT PRIMARY KEY,
    flight_name  VARCHAR(50) NOT NULL,
    price        DECIMAL(10,2) CHECK (price > 0),
    status       VARCHAR(20) DEFAULT 'Scheduled',
    created_date DATE DEFAULT (CURDATE())
);

INSERT INTO flight (flight_id, flight_name, price) VALUES
(1, 'SkyReserve 101', 4500),
(2, 'SkyReserve 102', 5200);

SELECT * FROM flight;

-- Testing constraints (the first three fail on purpose)
INSERT INTO flight (flight_id, flight_name, price) VALUES (1, 'Duplicate', 3000);
INSERT INTO flight (flight_id, flight_name, price) VALUES (3, NULL, 3000);
INSERT INTO flight (flight_id, flight_name, price) VALUES (4, 'Wrong Price', -500);
INSERT INTO flight (flight_id, flight_name, price) VALUES (5, 'SkyReserve 105', 6000);

SELECT * FROM flight;
