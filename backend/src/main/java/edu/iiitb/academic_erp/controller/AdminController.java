package edu.iiitb.academic_erp.controller;

import edu.iiitb.academic_erp.dto.ApiDtos.UserResponse;
import edu.iiitb.academic_erp.security.PortalPrincipal;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @GetMapping("/me")
    public UserResponse admin(@AuthenticationPrincipal PortalPrincipal principal) {
        return new UserResponse(principal.getEmail(), principal.getDisplayName(),
            principal.getRole(), principal.getEmployeeId());
    }
}
