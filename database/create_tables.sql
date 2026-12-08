-- Academic ERP | Use case 4.3: Employee View Salary History
-- MySQL 8.0+. In an integrated ERP, employees may already exist; retain the
-- existing Employees table and apply only the employee_salary table migration.
CREATE DATABASE IF NOT EXISTS academic_erp_salary CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE academic_erp_salary;

CREATE TABLE IF NOT EXISTS employees (
  employee_id VARCHAR(30) NOT NULL,
  first_name VARCHAR(80) NOT NULL,
  last_name VARCHAR(80) NOT NULL,
  email VARCHAR(190) NOT NULL,
  title VARCHAR(100) NULL,
  department_id BIGINT NULL,
  PRIMARY KEY (employee_id),
  CONSTRAINT uk_employee_email UNIQUE (email)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS employee_salary (
  id BIGINT NOT NULL AUTO_INCREMENT,
  employee_id VARCHAR(30) NOT NULL,
  payment_date DATE NOT NULL,
  amount DECIMAL(12,2) NOT NULL,
  description VARCHAR(500) NULL,
  PRIMARY KEY (id),
  CONSTRAINT fk_salary_employee FOREIGN KEY (employee_id)
    REFERENCES employees(employee_id) ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT chk_salary_amount CHECK (amount > 0),
  INDEX idx_salary_employee_date (employee_id, payment_date DESC)
) ENGINE=InnoDB;
