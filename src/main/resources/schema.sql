CREATE DATABASE IF NOT EXISTS foodfoundation;
USE foodfoundation;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(120),
    email VARCHAR(120) UNIQUE NOT NULL,
    phone VARCHAR(20),
    city VARCHAR(80),
    password VARCHAR(255),
    role VARCHAR(30),
    created_at DATETIME
);

CREATE TABLE IF NOT EXISTS food_donation (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    donor_name VARCHAR(120),
    donor_phone VARCHAR(20),
    food_name VARCHAR(120),
    food_type VARCHAR(80),
    quantity INT,
    city VARCHAR(80),
    pickup_address VARCHAR(255),
    ngo_preference VARCHAR(120),
    image_path VARCHAR(255),
    instructions TEXT,
    pickup_availability VARCHAR(100),
    pickup_date DATE,
    expiry_date DATE,
    status VARCHAR(30),
    created_at DATETIME,
    user_id BIGINT,
    ngo_id BIGINT,
    INDEX idx_food_donation_status (status),
    INDEX idx_food_donation_created_at (created_at)
);

CREATE TABLE IF NOT EXISTS ngo (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(120),
    city VARCHAR(80),
    contact_person VARCHAR(120),
    phone VARCHAR(20),
    rating DOUBLE,
    user_id BIGINT
);

CREATE TABLE IF NOT EXISTS volunteer (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(120),
    phone VARCHAR(20),
    city VARCHAR(80),
    vehicle_type VARCHAR(60),
    availability VARCHAR(80),
    user_id BIGINT
);

CREATE TABLE IF NOT EXISTS pickup_assignments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    donation_id BIGINT,
    volunteer_id BIGINT,
    route VARCHAR(200),
    eta VARCHAR(40),
    delivery_status VARCHAR(40),
    qr_code VARCHAR(120)
);

CREATE TABLE IF NOT EXISTS notification (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(120),
    message VARCHAR(255),
    type VARCHAR(30),
    created_at DATETIME,
    read_flag BIT,
    user_id BIGINT
);


CREATE TABLE IF NOT EXISTS analytics (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    metric_name VARCHAR(120),
    metric_category VARCHAR(80),
    metric_value DOUBLE,
    metric_month VARCHAR(20)
);
