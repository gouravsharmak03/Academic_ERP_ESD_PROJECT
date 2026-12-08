package edu.iiitb.academic_erp.controller;
import edu.iiitb.academic_erp.entity.*;
import edu.iiitb.academic_erp.security.PortalPrincipal;
import edu.iiitb.academic_erp.service.*;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.format.DateTimeFormatter;
@Controller
@RequestMapping("/employee")
public class EmployeeSalaryController {
 private final SalaryService service; private final SalarySlipService slips;
 public EmployeeSalaryController(SalaryService service,SalarySlipService slips){this.service=service;this.slips=slips;}
 @GetMapping("/salary") public String salary(@AuthenticationPrincipal PortalPrincipal p,Model model){
  Employee employee=service.getEmployee(p.getEmail());var history=service.history(p.getEmail());
  model.addAttribute("employee",employee);model.addAttribute("history",history);model.addAttribute("latest",history.isEmpty()?null:history.get(0));return "salary-history";
 }
 @GetMapping("/salary/{id}/slip") public ResponseEntity<byte[]> download(@AuthenticationPrincipal PortalPrincipal p,@PathVariable Long id){
  EmployeeSalary record=service.ownedRecord(p.getEmail(),id);byte[] pdf=slips.generate(record);
  String filename="salary-slip-"+record.getPaymentDate().format(DateTimeFormatter.ofPattern("yyyy-MM"))+".pdf";
  return ResponseEntity.ok().contentType(MediaType.APPLICATION_PDF).header(HttpHeaders.CONTENT_DISPOSITION,ContentDisposition.attachment().filename(filename).build().toString()).body(pdf);
 }
}
