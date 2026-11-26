
package com.sch.studentcollaborationhub;

import com.sch.studentcollaborationhub.model.Student;
import com.sch.studentcollaborationhub.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public String registerStudent(@ModelAttribute Student student) {

        // Public student registration must never create an admin.
        student.setRole("STUDENT");

        studentService.registerStudent(student);

        return "redirect:/login";
    }
}
