package com.hawana.springmvcproject;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/students")
public class HomeController {
    @Autowired
    private final projectRepository repository;

    public HomeController(projectRepository repository){
        this.repository = repository;
    }

    @GetMapping("/new")
    public String showForm(Model model){
        model.addAttribute("student",new Student());
        return "student-form";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student){
        repository.save(student);
        return "redirect:/students/list";
    }

    @GetMapping("list")
    public String listStudents(Model model){
        model.addAttribute("students", repository.findAll());
        return "student-list";
    }
}
