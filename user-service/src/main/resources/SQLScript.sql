-- 1️⃣ Create the database
CREATE DATABASE IF NOT EXISTS aurusbank_userservice;

-- 2️⃣ Use the database
USE aurusbank_userservice;

-- 3️⃣ Create the table
CREATE TABLE IF NOT EXISTS bank_user (
                                         account_number BIGINT NOT NULL AUTO_INCREMENT,  -- Primary key, auto-increment
                                         username VARCHAR(255) NOT NULL,                 -- Username of the user
    password VARCHAR(255) NOT NULL,                 -- Password (store hashed)
    phone_number VARCHAR(255) NOT NULL,            -- Phone number
    version BIGINT DEFAULT 0,                       -- JPA version field for optimistic locking
    PRIMARY KEY (account_number)
    );

-- 4️⃣ Insert a sample record
INSERT INTO bank_user (username, password, phone_number, version)
VALUES ('shivam-chauhan', 'securePassword123', '9876543210', 0);