-- Create customers table
CREATE TABLE IF NOT EXISTS customers (
                                         id BIGINT PRIMARY KEY,                  -- Auto-generated unique ID
                                         name VARCHAR(255) NOT NULL,                 -- Customer's name
    email VARCHAR(255) UNIQUE NOT NULL,         -- Customer's email, unique
    phone_number VARCHAR(20)                   -- Customer's phone number
    );

-- Create sequence for customer IDs
CREATE SEQUENCE IF NOT EXISTS customer_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


-- Create vehicles table with an optional foreign key to customers
CREATE TABLE IF NOT EXISTS vehicles (
                                        id BIGINT PRIMARY KEY,                   -- Auto-generated unique ID
                                        registration_number VARCHAR(50) UNIQUE NOT NULL,  -- Vehicle registration number (unique)
    last_odo INT,                               -- Last recorded odometer reading
    vehicle_type VARCHAR(50),                   -- Type of the vehicle (e.g., SUV, Sedan)
    last_service_date DATE,                     -- Date of the last service
    created_at DATE NOT NULL,                   -- Date when the vehicle record was created
    updated_at DATE NOT NULL,                   -- Date when the vehicle record was last updated
    customer_id BIGINT,                         -- FK for linking vehicles to customers (optional)
    CONSTRAINT fk_customer_id FOREIGN KEY (customer_id) REFERENCES customers(id) -- Optional foreign key relationship
    );

-- Create sequence for vehicle IDs
CREATE SEQUENCE IF NOT EXISTS vehicle_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


-- Create index for quicker search by registration_number
CREATE INDEX IF NOT EXISTS idx_registration_number ON vehicles(registration_number);