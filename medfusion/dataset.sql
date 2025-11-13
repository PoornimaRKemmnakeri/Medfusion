-- MedFusion dataset.sql
CREATE DATABASE IF NOT EXISTS MedFusion;
USE MedFusion;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    role ENUM('PATIENT','DOCTOR','ADMIN') NOT NULL
);

CREATE TABLE IF NOT EXISTS patients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    age INT,
    gender VARCHAR(10),
    address VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS doctors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    specialization VARCHAR(100),
    availability VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS medicines (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    description VARCHAR(255),
    price DECIMAL(10,2),
    stock INT
);

CREATE TABLE IF NOT EXISTS appointments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT,
    doctor_id BIGINT,
    appointment_date DATETIME,
    status ENUM('SCHEDULED','COMPLETED','CANCELLED') DEFAULT 'SCHEDULED',
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT,
    order_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(10,2),
    status ENUM('PENDING','DELIVERED','CANCELLED') DEFAULT 'PENDING',
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS order_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT,
    medicine_id BIGINT,
    quantity INT,
    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    FOREIGN KEY (medicine_id) REFERENCES medicines(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS reports (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT,
    report_name VARCHAR(100),
    file_path VARCHAR(255),
    upload_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS reminders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT,
    type ENUM('MEDICATION','APPOINTMENT','HEALTH_TIP'),
    message VARCHAR(255),
    schedule_time DATETIME,
    sent BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE
);

-- Sample data
INSERT INTO users (name,email,password,role) VALUES
('Aarav Mehta','aarav@example.com','pass123','PATIENT'),
('Dr. Neha Kapoor','neha.kapoor@example.com','docpass','DOCTOR'),
('Admin','admin@MedFusion.com','admin123','ADMIN');

INSERT INTO patients (user_id,age,gender,address) VALUES
(1,29,'Male','Delhi, India');

INSERT INTO doctors (user_id,specialization,availability) VALUES
(2,'Cardiology','Mon-Fri 10:00-14:00');

INSERT INTO medicines (name,description,price,stock) VALUES
('Paracetamol','Pain relief',45.00,100),
('Amoxicillin','Antibiotic',120.00,50),
('Cetrizine','Anti-allergy',25.00,200);

INSERT INTO appointments (patient_id,doctor_id,appointment_date,status) VALUES
(1,1,'2025-11-05 10:30:00','SCHEDULED');

INSERT INTO orders (patient_id,total_amount,status) VALUES
(1,190.00,'PENDING');

INSERT INTO order_items (order_id,medicine_id,quantity) VALUES
(1,1,2),(1,2,1);

INSERT INTO reports (patient_id,report_name,file_path) VALUES
(1,'Blood Test','/uploads/reports/blood_test.pdf');

INSERT INTO reminders (patient_id,type,message,schedule_time) VALUES
(1,'MEDICATION','Take Paracetamol at 9 PM','2025-11-02 21:00:00');

INSERT INTO reminders (message, reminder_time, completed) VALUES
('Take blood pressure medicine', '2025-11-04 09:00:00', false),
('Doctor appointment follow-up', '2025-11-05 15:30:00', false),
('Check lab report', '2025-11-06 10:00:00', true);

-- Insert sample reminders
INSERT INTO reminders (message, reminder_time, completed)
VALUES
('Take blood pressure medicine', '2025-11-04 09:00:00', false),
('Doctor appointment follow-up', '2025-11-05 15:30:00', false);
