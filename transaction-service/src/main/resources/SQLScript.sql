-- ==============================================
-- Database: aurusbank_transactions
-- ==============================================

CREATE DATABASE IF NOT EXISTS aurusbank_transactions;
USE aurusbank_transactions;

CREATE TABLE IF NOT EXISTS transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    account_number VARCHAR(20) NOT NULL,      -- reference to Account Service
    transaction_type ENUM('CREDIT','DEBIT') NOT NULL,
    amount DECIMAL(15,2) NOT NULL CHECK (amount > 0),
    description VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);

CREATE INDEX idx_account_number ON transactions(account_number);

-- Sample Data
INSERT INTO transactions (account_number, transaction_type, amount, description)
VALUES
('ACC1001', 'CREDIT', 2000.00, 'Salary Credit'),
('ACC1001', 'DEBIT', 500.00, 'Online Purchase'),
('ACC1002', 'CREDIT', 3000.00, 'Freelance Payment');
