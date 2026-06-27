-- ===============================
-- AutoNova Complete Database Schema
-- MySQL + Cloudinary आधारित media storage
-- ===============================
DROP DATABASE autonova_springboot;
CREATE DATABASE IF NOT EXISTS autonova_springboot;
USE autonova_springboot;

-- ===============================
-- USERS
-- ===============================
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    dealership_id BIGINT,
    brand_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===============================
-- BRANDS
-- ===============================
CREATE TABLE brands (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===============================
-- DEALERSHIPS
-- ===============================
CREATE TABLE dealerships (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    location VARCHAR(255),
    approved BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===============================
-- CARS
-- ===============================
CREATE TABLE cars (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    model VARCHAR(150) NOT NULL,
    variant VARCHAR(150),
    price DECIMAL(12,2) NOT NULL,
    brand_id BIGINT,
    specs TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===============================
-- INVENTORY
-- ===============================
CREATE TABLE inventory (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    dealership_id BIGINT NOT NULL,
    car_id BIGINT NOT NULL,
    quantity INT DEFAULT 0,
    status VARCHAR(50) DEFAULT 'AVAILABLE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===============================
-- APPOINTMENTS
-- ===============================
CREATE TABLE appointments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    customer_id BIGINT NOT NULL,
    dealership_id BIGINT NOT NULL,
    cse_id BIGINT,
    car_id BIGINT,
    appointment_date DATETIME,
    status VARCHAR(50) DEFAULT 'REQUESTED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===============================
-- BUY REQUESTS
-- ===============================
CREATE TABLE buy_requests (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    customer_id BIGINT NOT NULL,
    dealership_id BIGINT NOT NULL,
    car_id BIGINT NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING',
    finance_approved BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===============================
-- FINANCE DETAILS
-- ===============================
CREATE TABLE finance_details (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    buy_request_id BIGINT UNIQUE,
    loan_amount DECIMAL(12,2),
    emi DECIMAL(10,2),
    tenure INT,
    approved BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===============================
-- MEDIA (Cloudinary आधारित)
-- ===============================
CREATE TABLE media (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    public_id VARCHAR(255) NOT NULL,
    url VARCHAR(500) NOT NULL,
    format VARCHAR(50),
    width INT,
    height INT,
    uploaded_by BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===============================
-- CAR MEDIA (Multiple Images per Car)
-- ===============================
CREATE TABLE car_media (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    car_id BIGINT NOT NULL,
    media_id BIGINT NOT NULL,
    is_primary BOOLEAN DEFAULT FALSE,
    sort_order INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===============================
-- DISTRIBUTION REQUESTS (Unified Bi-directional)
-- ===============================
CREATE TABLE distribution_requests (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    brand_id BIGINT NOT NULL,
    dealership_id BIGINT NOT NULL,
    car_id BIGINT NOT NULL,
    quantity INT DEFAULT 1,
    status ENUM('PENDING', 'ACCEPTED', 'REJECTED', 'CANCELLED') DEFAULT 'PENDING',
    is_brand_initiated BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===============================
-- AUDIT LOGS (Optional but useful)
-- ===============================
CREATE TABLE audit_logs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    action VARCHAR(255),
    performed_by BIGINT,
    entity_name VARCHAR(100),
    entity_id BIGINT,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===============================
-- FOREIGN KEYS
-- ===============================

ALTER TABLE users
ADD CONSTRAINT fk_user_dealership
FOREIGN KEY (dealership_id) REFERENCES dealerships(id)
ON DELETE SET NULL;

ALTER TABLE users
ADD CONSTRAINT fk_user_brand
FOREIGN KEY (brand_id) REFERENCES brands(id)
ON DELETE SET NULL;

ALTER TABLE cars
ADD CONSTRAINT fk_car_brand
FOREIGN KEY (brand_id) REFERENCES brands(id)
ON DELETE CASCADE;

ALTER TABLE inventory
ADD CONSTRAINT fk_inventory_dealership
FOREIGN KEY (dealership_id) REFERENCES dealerships(id)
ON DELETE CASCADE;

ALTER TABLE inventory
ADD CONSTRAINT fk_inventory_car
FOREIGN KEY (car_id) REFERENCES cars(id)
ON DELETE CASCADE;

ALTER TABLE appointments
ADD CONSTRAINT fk_appointment_customer
FOREIGN KEY (customer_id) REFERENCES users(id);

ALTER TABLE appointments
ADD CONSTRAINT fk_appointment_dealership
FOREIGN KEY (dealership_id) REFERENCES dealerships(id);

ALTER TABLE appointments
ADD CONSTRAINT fk_appointment_cse
FOREIGN KEY (cse_id) REFERENCES users(id);

ALTER TABLE appointments
ADD CONSTRAINT fk_appointment_car
FOREIGN KEY (car_id) REFERENCES cars(id);

ALTER TABLE buy_requests
ADD CONSTRAINT fk_buy_customer
FOREIGN KEY (customer_id) REFERENCES users(id);

ALTER TABLE buy_requests
ADD CONSTRAINT fk_buy_dealership
FOREIGN KEY (dealership_id) REFERENCES dealerships(id);

ALTER TABLE buy_requests
ADD CONSTRAINT fk_buy_car
FOREIGN KEY (car_id) REFERENCES cars(id);

ALTER TABLE finance_details
ADD CONSTRAINT fk_finance_buy
FOREIGN KEY (buy_request_id) REFERENCES buy_requests(id)
ON DELETE CASCADE;

ALTER TABLE media
ADD CONSTRAINT fk_media_user
FOREIGN KEY (uploaded_by) REFERENCES users(id)
ON DELETE SET NULL;

ALTER TABLE car_media
ADD CONSTRAINT fk_car_media_car
FOREIGN KEY (car_id) REFERENCES cars(id)
ON DELETE CASCADE;

ALTER TABLE car_media
ADD CONSTRAINT fk_car_media_media
FOREIGN KEY (media_id) REFERENCES media(id)
ON DELETE CASCADE;

ALTER TABLE distribution_requests
ADD CONSTRAINT fk_dist_brand
FOREIGN KEY (brand_id) REFERENCES brands(id);

ALTER TABLE distribution_requests
ADD CONSTRAINT fk_dist_dealer
FOREIGN KEY (dealership_id) REFERENCES dealerships(id);

ALTER TABLE distribution_requests
ADD CONSTRAINT fk_dist_car
FOREIGN KEY (car_id) REFERENCES cars(id);

ALTER TABLE audit_logs
ADD CONSTRAINT fk_audit_user
FOREIGN KEY (performed_by) REFERENCES users(id)
ON DELETE SET NULL;

-- ===============================
-- INDEXES (Performance)
-- ===============================

CREATE INDEX idx_user_email ON users(email);
CREATE INDEX idx_inventory_dealership ON inventory(dealership_id);
CREATE INDEX idx_car_brand ON cars(brand_id);
CREATE INDEX idx_buy_request_status ON buy_requests(status);
CREATE INDEX idx_appointment_status ON appointments(status);

-- ===============================
-- INITIAL SEEDING DATA
-- Password for all users: 'password' (BCrypt: $2a$12$8xYHD.urLE5sYSOrIbEKOu.YmsCFT/7uPdNKZrpyQ07SPvZTCEEAC)
-- ===============================

-- 1. Brands
INSERT INTO brands (id, name, description) VALUES (1, 'Skoda', 'Skoda Automotive Ltd.');

-- 2. Dealerships
INSERT INTO dealerships (id, name, location, approved) VALUES (1, 'Luxury Motors', 'Downtown Metro', TRUE);

-- 3. Users
-- MASTER_ADMIN
INSERT INTO users (name, email, password, role) 
VALUES ('Master Admin', 'admin@autonova.com', '$2a$12$8xYHD.urLE5sYSOrIbEKOu.YmsCFT/7uPdNKZrpyQ07SPvZTCEEAC', 'MASTER_ADMIN');

-- BRAND
INSERT INTO users (name, email, password, role, brand_id) 
VALUES ('Tesla Rep', 'skoda@autonova.com', '$2a$12$8xYHD.urLE5sYSOrIbEKOu.YmsCFT/7uPdNKZrpyQ07SPvZTCEEAC', 'BRAND', 1);

-- MANAGER
INSERT INTO users (name, email, password, role, dealership_id) 
VALUES ('Manager John', 'manager@autonova.com', '$2a$12$8xYHD.urLE5sYSOrIbEKOu.YmsCFT/7uPdNKZrpyQ07SPvZTCEEAC', 'MANAGER', 1);

-- CUSTOMER
INSERT INTO users (name, email, password, role) 
VALUES ('Snehith', 'customer@autonova.com', '$2a$12$8xYHD.urLE5sYSOrIbEKOu.YmsCFT/7uPdNKZrpyQ07SPvZTCEEAC', 'CUSTOMER');

-- FINANCE_EXECUTIVE
INSERT INTO users (name, email, password, role) 
VALUES ('Finance Pro', 'finance@autonova.com', '$2a$12$8xYHD.urLE5sYSOrIbEKOu.YmsCFT/7uPdNKZrpyQ07SPvZTCEEAC', 'FINANCE_EXECUTIVE');

-- CUSTOMER_SERVICE_EXECUTIVE
INSERT INTO users (name, email, password, role) 
VALUES ('CSE Expert', 'cse@autonova.com', '$2a$12$8xYHD.urLE5sYSOrIbEKOu.YmsCFT/7uPdNKZrpyQ07SPvZTCEEAC', 'CUSTOMER_SERVICE_EXECUTIVE');