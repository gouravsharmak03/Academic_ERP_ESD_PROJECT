package edu.iiitb.academic_erp.service;
import edu.iiitb.academic_erp.entity.Employee;
import edu.iiitb.academic_erp.entity.EmployeeSalary;
import edu.iiitb.academic_erp.repository.EmployeeRepository;
import edu.iiitb.academic_erp.repository.EmployeeSalaryRepository;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class SalaryServiceTest {
 @Test void historyIsScopedToSignedInEmployee(){
  EmployeeRepository er=mock(EmployeeRepository.class);EmployeeSalaryRepository sr=mock(EmployeeSalaryRepository.class);
  Employee e=new Employee("EMP1001","Aarav","Mehta","aarav@example.edu","Faculty",10L);
  when(er.findByEmailIgnoreCase("aarav@example.edu")).thenReturn(Optional.of(e));
  when(sr.findByEmployee_EmployeeIdOrderByPaymentDateDesc("EMP1001")).thenReturn(List.of(new EmployeeSalary(e,LocalDate.of(2026,11,30),new BigDecimal("85000.00"),"Salary")));
  SalaryService service=new SalaryService(er,sr);
  assertEquals(1,service.history("aarav@example.edu").size());verify(sr).findByEmployee_EmployeeIdOrderByPaymentDateDesc("EMP1001");
 }
 @Test void missingEmployeeIsHandled(){
  EmployeeRepository er=mock(EmployeeRepository.class);EmployeeSalaryRepository sr=mock(EmployeeSalaryRepository.class);when(er.findByEmailIgnoreCase("missing@example.edu")).thenReturn(Optional.empty());
  SalaryService service=new SalaryService(er,sr);assertThrows(ResourceNotFoundException.class,()->service.history("missing@example.edu"));
 }
}
