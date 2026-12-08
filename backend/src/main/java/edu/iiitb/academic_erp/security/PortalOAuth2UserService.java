
package edu.iiitb.academic_erp.security;

import edu.iiitb.academic_erp.entity.Employee;
import edu.iiitb.academic_erp.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

@Service
public class PortalOAuth2UserService extends OidcUserService {

    private final EmployeeRepository employees;
    private final Set<String> admins;

    public PortalOAuth2UserService(
            EmployeeRepository employees,
            @Value("${app.security.admin-emails:}") String adminEmails
    ) {
        this.employees = employees;
        this.admins = new HashSet<>();

        for (String email : adminEmails.split(",")) {
            if (!email.isBlank()) {
                admins.add(email.trim().toLowerCase(Locale.ROOT));
            }
        }
    }

    @Override
    public OidcUser loadUser(OidcUserRequest request)
            throws OAuth2AuthenticationException {

        OidcUser user = super.loadUser(request);

        String email = user.getClaimAsString("email");

        Boolean emailVerified = user.getClaim("email_verified");

        if (email == null || !Boolean.TRUE.equals(emailVerified)) {
            throw new OAuth2AuthenticationException(
                    new OAuth2Error("invalid_email"),
                    "A verified Google email is required."
            );
        }

        String normalizedEmail =
                email.toLowerCase(Locale.ROOT);

        String displayName = Objects.toString(
                user.getClaimAsString("name"),
                email
        );

        // ADMIN role mapping
        if (admins.contains(normalizedEmail)) {

            return new PortalPrincipal(
                    user,
                    normalizedEmail,
                    "ADMIN",
                    null,
                    displayName
            );
        }

        // Normal employee lookup
        Employee employee = employees
                .findByEmailIgnoreCase(normalizedEmail)
                .orElseThrow(() ->
                        new OAuth2AuthenticationException(
                                new OAuth2Error("employee_not_registered"),
                                "No employee profile is linked to this Google account. Contact ERP administration."
                        )
                );

        return new PortalPrincipal(
                user,
                normalizedEmail,
                "USER",
                employee.getEmployeeId(),
                employee.getFullName()
        );
    }
}
