package com.sch.studentcollaborationhub;

import com.sch.studentcollaborationhub.model.Project;
import com.sch.studentcollaborationhub.model.JoinRequest;
import com.sch.studentcollaborationhub.service.ProjectService;
import com.sch.studentcollaborationhub.service.JoinRequestService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class ProjectController {

    private final ProjectService projectService;
    private final JoinRequestService joinRequestService;

    public ProjectController(ProjectService projectService,
                             JoinRequestService joinRequestService) {

        this.projectService = projectService;
        this.joinRequestService = joinRequestService;
    }

    @GetMapping("/projects")
    public String projects(Model model) {

        List<Project> projects = projectService.getAllProjects();

        Map<Long, List<JoinRequest>> joinRequests = new HashMap<>();

        for (Project project : projects) {
            joinRequests.put(
                    project.getId(),
                    joinRequestService.getRequestsByProject(project.getId())
            );
        }

        model.addAttribute("projects", projects);
        model.addAttribute("joinRequests", joinRequests);

        return "projects";
    }

    @PostMapping("/projects/add")
    public String addProject(@ModelAttribute Project project) {

        projectService.saveProject(project);

        return "redirect:/projects";
    }
}