package com.sch.studentcollaborationhub;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    
@GetMapping("/dashboard")
public String dashboard(
        jakarta.servlet.http.HttpSession session) {

    if (session.getAttribute("loggedInStudent") == null) {
        return "redirect:/login";
    }

    if (!"STUDENT".equals(session.getAttribute("userRole"))) {
        return "redirect:/admin";
    }

    return "dashboard";
}


}
