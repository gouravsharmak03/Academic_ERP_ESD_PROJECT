package edu.iiitb.academic_erp.controller;
import edu.iiitb.academic_erp.security.PortalPrincipal;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class PortalController {
 @GetMapping("/") public String root(){return "redirect:/login";}
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/home") public String home(@AuthenticationPrincipal PortalPrincipal p,RedirectAttributes ra){if(p==null)return "redirect:/login";if("ADMIN".equals(p.getRole()))return "redirect:/admin";return "redirect:/employee/salary";}
 @GetMapping("/admin") public String admin(){return "admin";}
}
