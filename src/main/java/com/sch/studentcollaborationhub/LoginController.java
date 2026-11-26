package com.sch.studentcollaborationhub;

import com.sch.studentcollaborationhub.model.Student;
import com.sch.studentcollaborationhub.repository.StudentRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class LoginController {

    private final StudentRepository studentRepository;

    public LoginController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Student Login Page
    @GetMapping("/login")
    public String studentLoginPage() {
        return "login";
    }

    // Student Login
    @PostMapping("/login")
    public String loginStudent(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {

        Optional<Student> student =
                studentRepository.findByEmailAndPassword(email, password);

        if (student.isPresent()
                && "STUDENT".equals(student.get().getRole())) {

            Student loggedInStudent = student.get();

            session.setAttribute("loggedInStudent", loggedInStudent.getId());
            session.setAttribute("studentName", loggedInStudent.getName());
            session.setAttribute("userRole", "STUDENT");

            return "redirect:/dashboard";
        }

        return "redirect:/login?error";
    }

    // Separate Admin Login Page
    @GetMapping("/admin/login")
    public String adminLoginPage() {
        return "admin-login";
    }

    // Admin Login
    @PostMapping("/admin/login")
    public String loginAdmin(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {

        Optional<Student> student =
                studentRepository.findByEmailAndPassword(email, password);

        if (student.isPresent()
                && "ADMIN".equals(student.get().getRole())) {

            Student loggedInAdmin = student.get();

            session.setAttribute("loggedInStudent", loggedInAdmin.getId());
            session.setAttribute("studentName", loggedInAdmin.getName());
            session.setAttribute("userRole", "ADMIN");

            return "redirect:/admin";
        }

        return "redirect:/admin/login?error";
    }
}