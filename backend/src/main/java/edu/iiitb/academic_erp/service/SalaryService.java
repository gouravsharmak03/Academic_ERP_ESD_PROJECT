package edu.iiitb.academic_erp.service;
import edu.iiitb.academic_erp.entity.*;
import edu.iiitb.academic_erp.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
@Transactional(readOnly=true)
public class SalaryService {
 private final EmployeeRepository employees; private final EmployeeSalaryRepository salaries;
 public SalaryService(EmployeeRepository employees,EmployeeSalaryRepository salaries){this.employees=employees;this.salaries=salaries;}
 public Employee getEmployee(String email){return employees.findByEmailIgnoreCase(email).orElseThrow(()->new ResourceNotFoundException("Employee profile was not found."));}
 public List<EmployeeSalary> history(String email){Employee e=getEmployee(email);return salaries.findByEmployee_EmployeeIdOrderByPaymentDateDesc(e.getEmployeeId());}
 public EmployeeSalary ownedRecord(String email,Long salaryId){Employee e=getEmployee(email);return salaries.findByIdAndEmployee_EmployeeId(salaryId,e.getEmployeeId()).orElseThrow(()->new ResourceNotFoundException("Salary record was not found for this employee."));}
}
