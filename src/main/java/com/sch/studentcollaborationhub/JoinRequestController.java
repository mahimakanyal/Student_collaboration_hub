package com.sch.studentcollaborationhub;

import com.sch.studentcollaborationhub.model.JoinRequest;
import com.sch.studentcollaborationhub.service.JoinRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class JoinRequestController {

    private final JoinRequestService joinRequestService;

    public JoinRequestController(JoinRequestService joinRequestService) {
        this.joinRequestService = joinRequestService;
    }

    @PostMapping("/projects/join")
    public String joinProject(
            @RequestParam Long projectId,
            @RequestParam String studentName,
            @RequestParam String studentEmail) {

        JoinRequest request = new JoinRequest();

        request.setProjectId(projectId);
        request.setStudentName(studentName);
        request.setStudentEmail(studentEmail);
        request.setStatus("Pending");

        joinRequestService.saveRequest(request);

        return "redirect:/projects";
    }

    @PostMapping("/projects/request/status")
    public String updateRequestStatus(
            @RequestParam Long requestId,
            @RequestParam String status) {

        JoinRequest request =
                joinRequestService.getRequestById(requestId);

        if (request != null) {
            request.setStatus(status);
            joinRequestService.saveRequest(request);
        }

        return "redirect:/projects";
    }
}