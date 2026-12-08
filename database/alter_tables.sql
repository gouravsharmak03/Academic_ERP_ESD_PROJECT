-- Migration example for an existing Academic ERP Employees table.
-- Run only after checking that equivalent columns/constraints do not already exist.
-- The UML reference has Employees(employee_id, first_name, last_name, email, title, ...)
-- and Employee_Salary(id, employee_id, payment_date, amount, description).
CREATE TABLE IF NOT EXISTS employee_salary (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  employee_id VARCHAR(30) NOT NULL,
  payment_date DATE NOT NULL,
  amount DECIMAL(12,2) NOT NULL,
  description VARCHAR(500),
  CONSTRAINT fk_salary_employee FOREIGN KEY (employee_id)
    REFERENCES employees(employee_id) ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT chk_salary_amount CHECK (amount > 0),
  INDEX idx_salary_employee_date (employee_id, payment_date DESC)
) ENGINE=InnoDB;
