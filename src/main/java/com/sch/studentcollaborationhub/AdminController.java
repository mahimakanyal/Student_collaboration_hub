
package com.sch.studentcollaborationhub;

import java.util.List;
import java.util.stream.Collectors;

import com.sch.studentcollaborationhub.model.Project;
import com.sch.studentcollaborationhub.service.ProjectService;

import com.sch.studentcollaborationhub.model.Student;
import com.sch.studentcollaborationhub.repository.StudentRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AdminController {

    private final StudentRepository studentRepository;
private final ProjectService projectService;

public AdminController(
        StudentRepository studentRepository,
        ProjectService projectService) {
    this.studentRepository = studentRepository;
    this.projectService = projectService;
}

    // Admin Dashboard
    @GetMapping("/admin")
    public String adminDashboard(
            HttpSession session,
            Model model) {

        if (!"ADMIN".equals(session.getAttribute("userRole"))) {
            return "redirect:/admin/login";
        }

        model.addAttribute("studentName", "Admin");
        return "admin-dashboard";
    }

// Admin Project Review
@GetMapping("/admin/projects")
public String reviewProjects(
        HttpSession session,
        Model model) {

    if (!"ADMIN".equals(session.getAttribute("userRole"))) {
        return "redirect:/admin/login";
    }

    List<Project> projects = projectService.getAllProjects();

    model.addAttribute("projects", projects);
    model.addAttribute("totalProjects", projects.size());

    long openProjects = projects.stream()
            .filter(p -> "Open".equalsIgnoreCase(p.getStatus()))
            .count();

    model.addAttribute("openProjects", openProjects);

    return "admin-projects";
}

// Update Project Progress
@PostMapping("/admin/projects/{id}/progress")
public String updateProjectProgress(
        @PathVariable Long id,
        @RequestParam Integer progress,
        HttpSession session) {

    if (!"ADMIN".equals(session.getAttribute("userRole"))) {
        return "redirect:/admin/login";
    }

    Project project = projectService.getAllProjects()
            .stream()
            .filter(p -> p.getId().equals(id))
            .findFirst()
            .orElse(null);

    if (project == null) {
        return "redirect:/admin/projects";
    }

    if (progress < 0 || progress > 100) {
        return "redirect:/admin/projects";
    }

    project.setProgress(progress);

    if (progress == 100) {
        project.setStatus("Completed");
    } else if (progress > 0) {
        project.setStatus("In Progress");
    } else {
        project.setStatus("Not Started");
    }

    projectService.saveProject(project);

    return "redirect:/admin/projects";
}

    // Student Management with Search
    @GetMapping("/admin/students")
    public String viewStudents(
            @RequestParam(required = false) String keyword,
            HttpSession session,
            Model model) {

        if (!"ADMIN".equals(session.getAttribute("userRole"))) {
            return "redirect:/admin/login";
        }

        List<Student> students = studentRepository.findAll()
                .stream()
                .filter(student ->
                        "STUDENT".equals(student.getRole()))
                .filter(student -> {
                    if (keyword == null || keyword.isBlank()) {
                        return true;
                    }

                    String search = keyword.trim().toLowerCase();

                    return (student.getName() != null &&
                            student.getName().toLowerCase().contains(search))
                            ||
                            (student.getEmail() != null &&
                            student.getEmail().toLowerCase().contains(search));
                })
                .collect(Collectors.toList());

        model.addAttribute("students", students);
        model.addAttribute("keyword", keyword);

        return "admin-students";
    }

    // View Individual Student Details
    @GetMapping("/admin/students/{id}")
    public String viewStudentDetails(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!"ADMIN".equals(session.getAttribute("userRole"))) {
            return "redirect:/admin/login";
        }

        Student student = studentRepository.findById(id).orElse(null);

        if (student == null || !"STUDENT".equals(student.getRole())) {
            return "redirect:/admin/students";
        }

        model.addAttribute("student", student);

        return "admin-student-details";
    }

    // Show Admin Registration Page
    @GetMapping("/admin/register")
    public String showAdminRegistration(
            HttpSession session) {

        if (!"ADMIN".equals(session.getAttribute("userRole"))) {
            return "redirect:/admin/login";
        }

        return "admin-register";
    }

    // Register Another Admin
    @PostMapping("/admin/register")
    public String registerAdmin(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            HttpSession session,
            Model model) {

        if (!"ADMIN".equals(session.getAttribute("userRole"))) {
            return "redirect:/admin/login";
        }

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match.");
            return "admin-register";
        }

        if (studentRepository.findByEmail(email).isPresent()) {
            model.addAttribute("error",
                    "This email is already registered.");
            return "admin-register";
        }

        Student admin = new Student();
        admin.setName(name);
        admin.setEmail(email);
        admin.setPassword(password);
        admin.setRole("ADMIN");

        studentRepository.save(admin);

        return "redirect:/admin?registered";
    }
}
