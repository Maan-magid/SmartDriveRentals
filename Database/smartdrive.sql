USE smartdrive_db;

CREATE TABLE cars (
    id INT AUTO_INCREMENT PRIMARY KEY,
    brand VARCHAR(50),
    model VARCHAR(50),
    year INT,
    plate_number VARCHAR(20)
);


SELECT * FROM cars;
DROP TABLE cars;
