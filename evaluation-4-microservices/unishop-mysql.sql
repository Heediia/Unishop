-- UniShop - a tiny microservices exercise: TWO MySQL databases, one per service
-- Run this as an admin user (root), for example from MySQL Workbench.

DROP DATABASE IF EXISTS unishop_catalogue;
DROP DATABASE IF EXISTS unishop_commandes;
CREATE DATABASE unishop_catalogue CHARACTER SET utf8mb4;
CREATE DATABASE unishop_commandes CHARACTER SET utf8mb4;

-- One account per service: each one can only touch its OWN database
DROP USER IF EXISTS 'catalogue_user'@'localhost';
DROP USER IF EXISTS 'commandes_user'@'localhost';
CREATE USER 'catalogue_user'@'localhost' IDENTIFIED BY 'catalogue_pwd';
CREATE USER 'commandes_user'@'localhost' IDENTIFIED BY 'commandes_pwd';
GRANT ALL PRIVILEGES ON unishop_catalogue.* TO 'catalogue_user'@'localhost';
GRANT ALL PRIVILEGES ON unishop_commandes.* TO 'commandes_user'@'localhost';
FLUSH PRIVILEGES;

-- Catalogue service database
USE unishop_catalogue;
CREATE TABLE produit (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    reference VARCHAR(20)   NOT NULL UNIQUE,
    nom       VARCHAR(100)  NOT NULL,
    prix      DECIMAL(10,2) NOT NULL,
    stock     INT           NOT NULL,
    CONSTRAINT ck_produit_stock CHECK (stock >= 0)
);
INSERT INTO produit (reference, nom, prix, stock) VALUES
    ('PRD-001', 'Stylo',           1.20, 100),
    ('PRD-002', 'Cahier A4',       3.50,  50),
    ('PRD-003', 'Gomme',           0.80, 200),
    ('PRD-004', 'Clavier USB',    24.90,  15),
    ('PRD-005', 'Souris sans fil', 19.90,   8);

-- Orders service database
-- Note: no foreign key to produit. That table lives in ANOTHER database,
-- owned by ANOTHER service, so produit_id is just an id — not a SQL reference.
USE unishop_commandes;
CREATE TABLE commandes (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    produit_id    BIGINT        NOT NULL,
    quantite      INT           NOT NULL,
    prix_unitaire DECIMAL(10,2) NOT NULL,
    statut        VARCHAR(20)   NOT NULL,
    date_creation DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT ck_commandes_quantite CHECK (quantite > 0)
);
