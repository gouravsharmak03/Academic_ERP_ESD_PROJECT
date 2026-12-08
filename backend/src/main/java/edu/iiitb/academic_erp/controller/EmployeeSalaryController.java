package edu.iiitb.academic_erp.controller;

import edu.iiitb.academic_erp.dto.ApiDtos.EmployeeResponse;
import edu.iiitb.academic_erp.dto.ApiDtos.SalaryHistoryResponse;
import edu.iiitb.academic_erp.dto.ApiDtos.SalaryRecordResponse;
import edu.iiitb.academic_erp.entity.Employee;
import edu.iiitb.academic_erp.entity.EmployeeSalary;
import edu.iiitb.academic_erp.security.PortalPrincipal;
import edu.iiitb.academic_erp.service.SalaryService;
import edu.iiitb.academic_erp.service.SalarySlipService;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/employee/salary")
public class EmployeeSalaryController {
    private final SalaryService service;
    private final SalarySlipService slips;

    public EmployeeSalaryController(SalaryService service, SalarySlipService slips) {
        this.service = service;
        this.slips = slips;
    }

    @GetMapping
    public SalaryHistoryResponse salary(@AuthenticationPrincipal PortalPrincipal principal) {
        Employee employee = service.getEmployee(principal.getEmail());
        List<EmployeeSalary> records = service.history(principal.getEmail());
        List<SalaryRecordResponse> history = records.stream().map(this::toResponse).toList();
        EmployeeResponse employeeResponse = new EmployeeResponse(
            employee.getEmployeeId(), employee.getFirstName(), employee.getLastName(),
            employee.getEmail(), employee.getTitle(), employee.getDepartmentId()
        );
        return new SalaryHistoryResponse(employeeResponse,
            history.isEmpty() ? null : history.get(0), history);
    }

    @GetMapping("/{id}/slip")
    public ResponseEntity<byte[]> download(
            @AuthenticationPrincipal PortalPrincipal principal,
            @PathVariable Long id
    ) {
        EmployeeSalary record = service.ownedRecord(principal.getEmail(), id);
        byte[] pdf = slips.generate(record);
        String filename = "salary-slip-" + record.getPaymentDate()
            .format(DateTimeFormatter.ofPattern("yyyy-MM")) + ".pdf";
        return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_PDF)
            .header(HttpHeaders.CONTENT_DISPOSITION,
                ContentDisposition.attachment().filename(filename).build().toString())
            .body(pdf);
    }

    private SalaryRecordResponse toResponse(EmployeeSalary record) {
        return new SalaryRecordResponse(record.getId(), record.getPaymentDate(),
            record.getAmount(), record.getDescription());
    }
}
