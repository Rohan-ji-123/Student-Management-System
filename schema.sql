CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;
 
CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    roll_no INT
);
 