# Database Design – Academic ERP Use Case 4.3

## 1. Scope and source alignment
The Academic ERP UML reference contains `Employees` and `Employee_Salary`. The allocated use case 4.3 asks an employee to log in, view salary information and salary disbursement history, and download the salary slip for a selected month. The design below limits itself to the relevant classes and their relationship.

## 2. Conceptual design
- **Employee** represents a university employee. `employeeId` is the primary identifier; `email` is unique and is used to map a verified Google identity to an employee record.
- **EmployeeSalary** represents one salary disbursement. It stores payment date, amount and a short description.
- Relationship: Employee `1` —— `0..*` EmployeeSalary. Every salary payment is associated with exactly one employee.

```mermaid
classDiagram
  class Employee {
    +String employeeId <<PK>>
    +String firstName
    +String lastName
    +String email <<unique>>
    +String title
    +Long departmentId
  }
  class EmployeeSalary {
    +Long id <<PK>>
    +String employeeId <<FK>>
    +LocalDate paymentDate
    +BigDecimal amount
    +String description
  }
  Employee "1" --> "0..*" EmployeeSalary : receives
```

## 3. Logical design / ORM mapping
| Relation | Attribute | Type | Constraint |
|---|---|---|---|
| Employees | employee_id | VARCHAR(30) | PK |
| Employees | first_name | VARCHAR(80) | NOT NULL |
| Employees | last_name | VARCHAR(80) | NOT NULL |
| Employees | email | VARCHAR(190) | NOT NULL, UNIQUE |
| Employees | title | VARCHAR(100) | NULL |
| Employees | department_id | BIGINT | NULL; reference to department module when integrated |
| Employee_Salary | id | BIGINT | PK, AUTO_INCREMENT |
| Employee_Salary | employee_id | VARCHAR(30) | FK → Employees.employee_id, NOT NULL |
| Employee_Salary | payment_date | DATE | NOT NULL |
| Employee_Salary | amount | DECIMAL(12,2) | NOT NULL, CHECK > 0 |
| Employee_Salary | description | VARCHAR(500) | NULL |

**ORM:** `Employee` is mapped as a JPA entity with `employee_id` as its ID. `EmployeeSalary` is mapped as a JPA entity with a `@ManyToOne(fetch = LAZY)` relationship to Employee. The salary repository queries by `employee.employeeId`; the download repository query includes both salary record ID and employee ID to enforce record ownership.

## 4. Implementation design
- `database/create_tables.sql`: creates the focused schema and both relevant tables for a standalone demonstration.
- `database/alter_tables.sql`: creates the salary table for an existing ERP Employees table; inspect the existing parent column type before applying.
- `database/insert_data.sql`: inserts fictional demo employee and salary records.

## 5. Integrity and security
1. A salary record cannot exist without a corresponding employee because of the foreign key.
2. Positive salary amounts are enforced by a database check and Java validation annotation.
3. Employee email is unique to avoid ambiguous OAuth identity mapping.
4. Employee history and slip retrieval are scoped to the authenticated employee ID, not a user-supplied employee ID.
5. Salary amounts are stored as `DECIMAL`, represented in Java as `BigDecimal` to avoid floating-point rounding errors.
