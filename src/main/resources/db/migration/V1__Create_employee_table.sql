-- Create enum types
CREATE TYPE gender_type AS ENUM ('MALE', 'FEMALE', 'OTHER', 'PREFER_NOT_TO_SAY');
CREATE TYPE marital_status_type AS ENUM ('SINGLE', 'MARRIED', 'DIVORCED', 'WIDOWED', 'SEPARATED', 'CIVIL_PARTNERSHIP', 'OTHER');
CREATE TYPE religion_type AS ENUM ('CHRISTIANITY', 'ISLAM', 'HINDUISM', 'BUDDHISM', 'JUDAISM', 'SIKHISM', 'ATHEISM', 'AGNOSTICISM', 'OTHER', 'PREFER_NOT_TO_SAY');
CREATE TYPE blood_group_type AS ENUM ('A_POSITIVE', 'A_NEGATIVE', 'B_POSITIVE', 'B_NEGATIVE', 'AB_POSITIVE', 'AB_NEGATIVE', 'O_POSITIVE', 'O_NEGATIVE', 'UNKNOWN');

-- Create employee table
CREATE TABLE hv_employee (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(50),
    first_name VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    full_name VARCHAR(255),
    gender VARCHAR(20),
    date_of_birth DATE,
    city_of_birth VARCHAR(100),
    country_of_birth VARCHAR(100),
    marital_status VARCHAR(20),
    religion VARCHAR(30),
    nationality_id VARCHAR(50),
    blood_group VARCHAR(15),
    
    -- identification fields
    nic VARCHAR(50),
    passport VARCHAR(50),
    passport_expiry_date DATE
);

-- Create indexes for frequently queried columns
CREATE INDEX idx_employee_name ON hv_employee(first_name, surname);
CREATE INDEX idx_employee_nationality ON hv_employee(nationality_id);
CREATE INDEX idx_employee_nic ON hv_employee(nic);
CREATE INDEX idx_employee_passport ON hv_employee(passport);

-- Add comment to table
COMMENT ON TABLE hv_employee IS 'Employee information table with identification details'; 