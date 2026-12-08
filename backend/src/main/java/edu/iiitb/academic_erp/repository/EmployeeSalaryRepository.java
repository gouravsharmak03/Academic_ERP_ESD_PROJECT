package edu.iiitb.academic_erp.repository;
import edu.iiitb.academic_erp.entity.EmployeeSalary;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface EmployeeSalaryRepository extends JpaRepository<EmployeeSalary,Long> {
 List<EmployeeSalary> findByEmployee_EmployeeIdOrderByPaymentDateDesc(String employeeId);
 Optional<EmployeeSalary> findByIdAndEmployee_EmployeeId(Long id,String employeeId);
}
