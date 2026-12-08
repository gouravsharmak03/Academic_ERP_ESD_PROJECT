package edu.iiitb.academic_erp.controller;

import edu.iiitb.academic_erp.dto.ApiDtos.UserResponse;
import edu.iiitb.academic_erp.security.PortalPrincipal;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class PortalController {

    @GetMapping("/csrf")
    public Map<String, String> csrf(CsrfToken token, HttpServletRequest request) {
        return Map.of("token", token.getToken());
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> currentUser(@AuthenticationPrincipal PortalPrincipal principal) {
        return ResponseEntity.ok(new UserResponse(
            principal.getEmail(), principal.getDisplayName(), principal.getRole(), principal.getEmployeeId()
        ));
    }
}
