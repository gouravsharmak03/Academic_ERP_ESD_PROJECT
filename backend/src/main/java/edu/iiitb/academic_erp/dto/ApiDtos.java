package edu.iiitb.academic_erp.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public final class ApiDtos {
    private ApiDtos() {}

    public record UserResponse(String email, String displayName, String role, String employeeId) {}
    public record EmployeeResponse(String employeeId, String firstName, String lastName,
                                   String email, String title, Long departmentId) {}
    public record SalaryRecordResponse(Long id, LocalDate paymentDate, BigDecimal amount,
                                       String description) {}
    public record SalaryHistoryResponse(EmployeeResponse employee, SalaryRecordResponse latest,
                                        List<SalaryRecordResponse> history) {}
    public record ErrorResponse(String message) {}
}
