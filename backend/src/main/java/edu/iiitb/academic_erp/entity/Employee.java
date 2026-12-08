package edu.iiitb.academic_erp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "employees", uniqueConstraints = @UniqueConstraint(name = "uk_employee_email", columnNames = "email"))
public class Employee {
    @Id @Column(name = "employee_id", length = 30)
    private String employeeId;
    @NotBlank @Column(name = "first_name", nullable = false, length = 80)
    private String firstName;
    @NotBlank @Column(name = "last_name", nullable = false, length = 80)
    private String lastName;
    @Email @NotBlank @Column(nullable = false, length = 190)
    private String email;
    @Column(length = 100) private String title;
    @Column(name = "department_id") private Long departmentId;
    protected Employee() {}
    public Employee(String employeeId, String firstName, String lastName, String email, String title, Long departmentId) {
        this.employeeId=employeeId; this.firstName=firstName; this.lastName=lastName; this.email=email; this.title=title; this.departmentId=departmentId;
    }
    public String getEmployeeId(){return employeeId;} public String getFirstName(){return firstName;} public String getLastName(){return lastName;}
    public String getEmail(){return email;} public String getTitle(){return title;} public Long getDepartmentId(){return departmentId;}
    public String getFullName(){return firstName+" "+lastName;}
}
