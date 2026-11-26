
package com.sch.studentcollaborationhub;

import com.sch.studentcollaborationhub.service.GeminiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AIToolsController {

    private final GeminiService geminiService;

    public AIToolsController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping("/ai-tools")
    public String aiTools(Model model) {
        model.addAttribute("summary", "");
        model.addAttribute("questions", "");
        model.addAttribute("originalText", "");
        return "ai-tools";
    }

    @PostMapping("/ai-tools/summary")
    public String generateSummary(
            @RequestParam("text") String text,
            Model model) {

        model.addAttribute("originalText", text);
        model.addAttribute("questions", "");

        try {
            String summary = geminiService.generateSummary(text);
            model.addAttribute("summary", summary);
        } catch (Exception e) {
            model.addAttribute("summary", "");
            model.addAttribute(
                    "error",
                    "Summary not generated. Please check your API configuration and try again."
            );
            e.printStackTrace();
        }

        return "ai-tools";
    }

    @PostMapping("/ai-tools/questions")
    public String generateQuestions(
            @RequestParam("text") String text,
            Model model) {

        model.addAttribute("originalText", text);
        model.addAttribute("summary", "");

        try {
            String questions = geminiService.generateQuestions(text);
            model.addAttribute("questions", questions);
        } catch (Exception e) {
            model.addAttribute("questions", "");
            model.addAttribute(
                    "error",
                    "Questions not generated. Please check your API configuration and try again."
            );
            e.printStackTrace();
        }

        return "ai-tools";
    }
}