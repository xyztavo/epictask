package br.com.etecia.epictask.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.etecia.epictask.model.Task;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequestMapping("/tasks")
public class TaskController {
    
    private List<Task> repository = new ArrayList<>();

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", repository);

        return "tasks";
    }
    @GetMapping("/form")
    public String showForm() {
        return "form";
    }
    @PostMapping("/form")
    public String create(Task task) {
        System.out.println(task);      
        repository.add(task);
        return "form";
    }
    
}


