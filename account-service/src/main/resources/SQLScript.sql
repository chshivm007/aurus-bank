-- ==============================================
-- Database: aurusbank_accounts
-- ==============================================

CREATE DATABASE IF NOT EXISTS aurusbank_accounts;
USE aurusbank_accounts;

CREATE TABLE IF NOT EXISTS accounts (
    account_number VARCHAR(20) PRIMARY KEY,   -- unique bank account number
    user_id INT NOT NULL,                     -- reference to User Service
    account_type ENUM('SAVINGS','CURRENT') NOT NULL,
    balance DECIMAL(15,2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);

CREATE INDEX idx_user_id ON accounts(user_id);

-- Sample Data
INSERT INTO accounts (account_number, user_id, account_type, balance)
VALUES
('ACC1001', 1, 'SAVINGS', 5000.00),
('ACC1002', 2, 'CURRENT', 12000.00);
