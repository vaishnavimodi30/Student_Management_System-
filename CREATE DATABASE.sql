CREATE DATABASE sms;
USE sms;
CREATE TABLE students(
    id INT PRIMARY KEY,
    name VARCHAR(26),
    course VARCHAR(35),
    city VARCHAR(25),
    total_marks INT,
    phone VARCHAR(10)
);
