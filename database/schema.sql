-- Optional explicit schema bootstrap; compose automatically runs init.sql to create databases.
-- Hibernate's development schema-update mode can also create these tables.
USE auth_service;
CREATE TABLE IF NOT EXISTS account (id BIGINT AUTO_INCREMENT PRIMARY KEY, username VARCHAR(255) NOT NULL UNIQUE, password_hash VARCHAR(255), role VARCHAR(255));
USE user_service;
CREATE TABLE IF NOT EXISTS user_profile (id BIGINT AUTO_INCREMENT PRIMARY KEY, username VARCHAR(255), full_name VARCHAR(255), email VARCHAR(255), role VARCHAR(255));
USE product_service;
CREATE TABLE IF NOT EXISTS product (id BIGINT AUTO_INCREMENT PRIMARY KEY, sku VARCHAR(255) UNIQUE, name VARCHAR(255), category VARCHAR(255), unit_price DECIMAL(38,2), minimum_stock INT NOT NULL DEFAULT 0);
CREATE TABLE IF NOT EXISTS category (id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(255) UNIQUE);
USE supplier_service;
CREATE TABLE IF NOT EXISTS supplier (id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(255), email VARCHAR(255), phone VARCHAR(255), address VARCHAR(255));
USE warehouse_service;
CREATE TABLE IF NOT EXISTS warehouse (id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(255), location VARCHAR(255), capacity INT NOT NULL DEFAULT 0);
USE inventory_service;
CREATE TABLE IF NOT EXISTS stock (id BIGINT AUTO_INCREMENT PRIMARY KEY, product_id BIGINT, warehouse_id BIGINT, quantity INT NOT NULL DEFAULT 0, minimum_stock INT NOT NULL DEFAULT 0, UNIQUE(product_id,warehouse_id));
CREATE TABLE IF NOT EXISTS movement (id BIGINT AUTO_INCREMENT PRIMARY KEY, stock_id BIGINT, direction VARCHAR(255), quantity INT NOT NULL DEFAULT 0, balance INT NOT NULL DEFAULT 0, performed_by VARCHAR(255), created_at DATETIME(6));
USE purchase_order_service;
CREATE TABLE IF NOT EXISTS purchase_order (id BIGINT AUTO_INCREMENT PRIMARY KEY, supplier_id BIGINT, product_id BIGINT, warehouse_id BIGINT, quantity INT NOT NULL DEFAULT 0, unit_price DECIMAL(38,2), status VARCHAR(255));
USE notification_service;
CREATE TABLE IF NOT EXISTS notification (id BIGINT AUTO_INCREMENT PRIMARY KEY, message VARCHAR(255), created_at DATETIME(6));
