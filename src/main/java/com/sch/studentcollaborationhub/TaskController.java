package com.sch.studentcollaborationhub;

import com.sch.studentcollaborationhub.model.Task;
import com.sch.studentcollaborationhub.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/tasks")
    public String tasks(Model model) {

        model.addAttribute("tasks", taskService.getAllTasks());

        return "tasks";
    }

    @PostMapping("/tasks/add")
    public String addTask(@ModelAttribute Task task) {

        taskService.saveTask(task);

        return "redirect:/tasks";
    }

    @PostMapping("/tasks/status")
    public String updateTaskStatus(
            @RequestParam Long taskId,
            @RequestParam String status) {

        Task task = taskService.getTaskById(taskId);

        if (task != null) {
            task.setStatus(status);
            taskService.saveTask(task);
        }

        return "redirect:/tasks";
    }
}