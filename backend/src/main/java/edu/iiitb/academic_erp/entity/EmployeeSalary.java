package edu.iiitb.academic_erp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="employee_salary", indexes=@Index(name="idx_salary_employee_date", columnList="employee_id,payment_date"))
public class EmployeeSalary {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotNull @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="employee_id", nullable=false, foreignKey=@ForeignKey(name="fk_salary_employee"))
    private Employee employee;
    @NotNull @Column(name="payment_date", nullable=false) private LocalDate paymentDate;
    @NotNull @DecimalMin("0.01") @Column(nullable=false, precision=12, scale=2) private BigDecimal amount;
    @Column(length=500) private String description;
    protected EmployeeSalary() {}
    public EmployeeSalary(Employee employee, LocalDate paymentDate, BigDecimal amount, String description) {
        this.employee=employee; this.paymentDate=paymentDate; this.amount=amount; this.description=description;
    }
    public Long getId(){return id;} public Employee getEmployee(){return employee;} public LocalDate getPaymentDate(){return paymentDate;}
    public BigDecimal getAmount(){return amount;} public String getDescription(){return description;}
}
