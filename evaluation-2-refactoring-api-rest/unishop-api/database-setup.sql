-- UniShop API (Evaluation 2): create the database and its user (run as root).
-- Tables are created automatically by Hibernate (spring.jpa.hibernate.ddl-auto=update).
CREATE DATABASE IF NOT EXISTS unishop CHARACTER SET utf8mb4;
CREATE USER IF NOT EXISTS 'unishop'@'localhost' IDENTIFIED BY 'unishop';
GRANT ALL PRIVILEGES ON unishop.* TO 'unishop'@'localhost';
FLUSH PRIVILEGES;
