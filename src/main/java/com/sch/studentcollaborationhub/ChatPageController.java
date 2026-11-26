
package com.sch.studentcollaborationhub;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatPageController {

    @GetMapping("/chat")
    public String chatPage(HttpSession session, Model model) {

        if (session.getAttribute("loggedInStudent") == null) {
            return "redirect:/login";
        }

        if (!"STUDENT".equals(session.getAttribute("userRole"))) {
            return "redirect:/admin";
        }

        model.addAttribute(
            "studentName",
            session.getAttribute("studentName")
        );

        return "chat";
    }
}
