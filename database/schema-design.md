# Smart Clinic Management System – MySQL Database Schema Design

## 1. Introduction

The Smart Clinic Management System uses MySQL as its relational database management system. The database is designed to manage doctors, patients, appointments, prescriptions, and administrators.

The database uses primary keys, foreign keys, appropriate data types, constraints, and indexes to maintain data integrity and support efficient data retrieval.

## 2. Database Name

```sql
CREATE DATABASE smart_clinic;
USE smart_clinic;
```

## 3. Table Design

### Table 1: Doctors

Stores doctor information, login credentials, specialization, and availability.

| Field Name | Data Type | Description |
|---|---|---|
| doctor_id | BIGINT | Primary key |
| name | VARCHAR(100) | Doctor's full name |
| email | VARCHAR(150) | Unique email address |
| password | VARCHAR(255) | Encrypted password |
| phone | VARCHAR(20) | Contact number |
| specialization | VARCHAR(100) | Medical specialization |
| available_times | JSON | Available appointment times |

### Table 2: Patients

Stores patient registration and contact information.

| Field Name | Data Type | Description |
|---|---|---|
| patient_id | BIGINT | Primary key |
| name | VARCHAR(100) | Patient's full name |
| email | VARCHAR(150) | Unique email address |
| password | VARCHAR(255) | Encrypted password |
| phone | VARCHAR(20) | Contact number |
| date_of_birth | DATE | Patient's date of birth |
| address | VARCHAR(255) | Residential address |

### Table 3: Appointments

Stores appointment bookings between doctors and patients.

| Field Name | Data Type | Description |
|---|---|---|
| appointment_id | BIGINT | Primary key |
| doctor_id | BIGINT | Foreign key referencing Doctors |
| patient_id | BIGINT | Foreign key referencing Patients |
| appointment_time | DATETIME | Appointment date and time |
| status | VARCHAR(30) | Appointment status |
| reason | VARCHAR(255) | Reason for appointment |

### Table 4: Prescriptions

Stores prescriptions issued by doctors to patients.

| Field Name | Data Type | Description |
|---|---|---|
| prescription_id | BIGINT | Primary key |
| appointment_id | BIGINT | Foreign key referencing Appointments |
| doctor_id | BIGINT | Foreign key referencing Doctors |
| patient_id | BIGINT | Foreign key referencing Patients |
| medication | VARCHAR(255) | Prescribed medication |
| dosage | VARCHAR(100) | Medication dosage |
| instructions | TEXT | Additional instructions |
| prescription_date | DATETIME | Date of prescription |

### Table 5: Admins

Stores administrator login and account information.

| Field Name | Data Type | Description |
|---|---|---|
| admin_id | BIGINT | Primary key |
| name | VARCHAR(100) | Administrator's name |
| email | VARCHAR(150) | Unique email address |
| password | VARCHAR(255) | Encrypted password |

## 4. SQL Table Creation

```sql
CREATE TABLE Doctors (
    doctor_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    specialization VARCHAR(100) NOT NULL,
    available_times JSON
);

CREATE TABLE Patients (
    patient_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    date_of_birth DATE,
    address VARCHAR(255)
);

CREATE TABLE Admins (
    admin_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE Appointments (
    appointment_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    doctor_id BIGINT NOT NULL,
    patient_id BIGINT NOT NULL,
    appointment_time DATETIME NOT NULL,
    status VARCHAR(30) DEFAULT 'BOOKED',
    reason VARCHAR(255),

    CONSTRAINT fk_appointment_doctor
        FOREIGN KEY (doctor_id)
        REFERENCES Doctors(doctor_id),

    CONSTRAINT fk_appointment_patient
        FOREIGN KEY (patient_id)
        REFERENCES Patients(patient_id)
);

CREATE TABLE Prescriptions (
    prescription_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    appointment_id BIGINT NOT NULL,
    doctor_id BIGINT NOT NULL,
    patient_id BIGINT NOT NULL,
    medication VARCHAR(255) NOT NULL,
    dosage VARCHAR(100),
    instructions TEXT,
    prescription_date DATETIME DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_prescription_appointment
        FOREIGN KEY (appointment_id)
        REFERENCES Appointments(appointment_id),

    CONSTRAINT fk_prescription_doctor
        FOREIGN KEY (doctor_id)
        REFERENCES Doctors(doctor_id),

    CONSTRAINT fk_prescription_patient
        FOREIGN KEY (patient_id)
        REFERENCES Patients(patient_id)
);
```

## 5. Relationships Between Tables

1. Doctors and Appointments: One doctor can have multiple appointments. Each appointment belongs to one doctor.
2. Patients and Appointments: One patient can book multiple appointments. Each appointment belongs to one patient.
3. Appointments and Prescriptions: An appointment can have prescriptions associated with it.
4. Doctors and Prescriptions: One doctor can issue multiple prescriptions.
5. Patients and Prescriptions: One patient can receive multiple prescriptions.

## 6. Indexing Strategy

Indexes are used to improve query performance when retrieving records.

```sql
CREATE INDEX idx_doctor_specialization
ON Doctors(specialization);

CREATE INDEX idx_appointment_doctor_date
ON Appointments(doctor_id, appointment_time);

CREATE INDEX idx_appointment_patient
ON Appointments(patient_id);

CREATE INDEX idx_prescription_patient
ON Prescriptions(patient_id);
```

## 7. Conclusion

The MySQL database design provides a structured foundation for the Smart Clinic Management System. It supports doctor and patient management, appointment scheduling, prescription management, and administrator access.

Primary keys and foreign key relationships maintain referential integrity, while indexes improve the performance of frequently executed queries. The design supports the core functional requirements of the application.
