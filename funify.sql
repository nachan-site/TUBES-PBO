-- Database schema for Funify (XAMPP MySQL / MariaDB)
CREATE DATABASE IF NOT EXISTS funify
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE funify;

CREATE TABLE IF NOT EXISTS category (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL,
    description TEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS furniture (
    furniture_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    category_id INT NOT NULL,
    price INT NOT NULL DEFAULT 0,
    material VARCHAR(100),
    stock INT NOT NULL DEFAULT 0,
    room_type VARCHAR(100),
    vibe VARCHAR(100),
    image_path VARCHAR(255),
    CONSTRAINT fk_furniture_category
        FOREIGN KEY (category_id) REFERENCES category(category_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
