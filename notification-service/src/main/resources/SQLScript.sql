-- ==============================================
-- Database: aurusbank_notifications
-- ==============================================

CREATE DATABASE IF NOT EXISTS aurusbank_notifications;
USE aurusbank_notifications;

CREATE TABLE IF NOT EXISTS notifications (
    notification_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,                     -- reference to User Service
    message VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);

CREATE INDEX idx_user_id ON notifications(user_id);

-- Sample Data
INSERT INTO notifications (user_id, message)
VALUES
(1, 'Welcome to AurusBank!'),
(2, 'Your account has been successfully created.');
