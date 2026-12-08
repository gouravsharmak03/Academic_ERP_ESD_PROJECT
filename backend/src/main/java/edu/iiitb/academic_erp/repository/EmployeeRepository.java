package edu.iiitb.academic_erp.repository;
import edu.iiitb.academic_erp.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface EmployeeRepository extends JpaRepository<Employee,String> { Optional<Employee> findByEmailIgnoreCase(String email); }
