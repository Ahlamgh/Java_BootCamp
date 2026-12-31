CREATE DATABASE e_commerce ;
use e_commerce;

CREATE TABLE Category (
    id INT AUTO_INCREMENT PRIMARY KEY ,
    name VARCHAR(50) NOT NULL
);

CREATE TABLE merchant(
    id INT AUTO_INCREMENT PRIMARY KEY ,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE product(
    id INT AUTO_INCREMENT PRIMARY KEY ,
    name VARCHAR(150) not null ,
    price DOUBLE DEFAULT 0,
    category_id INT,
    FOREIGN KEY (category_id) REFERENCES Category(id)
);

CREATE TABLE merchant_stock(
    id INT AUTO_INCREMENT PRIMARY KEY ,
    product_id INT,
    merchant_id INT,
    stock INT DEFAULT 0,
    FOREIGN KEY (product_id) REFERENCES product(id),
    FOREIGN KEY (merchant_id) REFERENCES merchant(id)
);