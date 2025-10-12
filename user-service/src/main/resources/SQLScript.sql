-- ==============================================
-- Database: aurusbank_users
-- ==============================================

CREATE DATABASE IF NOT EXISTS aurusbank_users;
USE aurusbank_users;

CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('USER','ADMIN') DEFAULT 'USER',
    phone_number VARCHAR(15),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);

CREATE INDEX idx_email ON users(email);
CREATE INDEX idx_phone_number ON users(phone_number);

-- Sample Data
INSERT INTO users (full_name, email, password, role, phone_number)
VALUES
('Shivam Chauhan', 'shivam@example.com', 'hashed_password_1', 'USER', '9876543210'),
('Admin User', 'admin@example.com', 'hashed_password_2', 'ADMIN', '9123456780');
