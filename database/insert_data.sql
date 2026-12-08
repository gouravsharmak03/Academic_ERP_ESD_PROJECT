USE academic_erp_salary;
-- DEMO DATA ONLY. Replace with approved test accounts before deployment.
INSERT INTO employees(employee_id,first_name,last_name,email,title,department_id) VALUES
('EMP1001','Aarav','Mehta','aarav.mehta@example.edu','Assistant Professor',10),
('EMP1002','Nisha','Rao','nisha.rao@example.edu','HR Executive',20)
ON DUPLICATE KEY UPDATE first_name=VALUES(first_name),last_name=VALUES(last_name),title=VALUES(title);

INSERT INTO employee_salary(employee_id,payment_date,amount,description) VALUES
('EMP1001','2026-09-30',85000.00,'September 2026 salary'),
('EMP1001','2026-10-31',85000.00,'October 2026 salary'),
('EMP1001','2026-11-30',87500.00,'November 2026 salary including revision'),
('EMP1002','2026-09-30',62000.00,'September 2026 salary'),
('EMP1002','2026-10-31',62000.00,'October 2026 salary');
