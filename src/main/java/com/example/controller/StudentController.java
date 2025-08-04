package com.example.controller;

import com.example.entity.Student;
import com.example.entity.Scheme;
import com.example.service.SchemeService;
import com.example.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StudentController {

    private final StudentService studentService;
    private final SchemeService schemeService;

    public StudentController(StudentService studentService, SchemeService schemeService) {
        this.studentService = studentService;
        this.schemeService = schemeService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(@ModelAttribute Student student, Model model) {
        // Save student to DB
        Student savedStudent = studentService.saveStudent(student);

        // Get recommendations based on saved student data
        List<Scheme> recommendedSchemes = schemeService.getRecommendedSchemes(
                savedStudent.getCaste(),
                savedStudent.getAge(),
                savedStudent.getDifferentlyAbled(),
                savedStudent.getIncome());

        model.addAttribute("schemes", recommendedSchemes);
        model.addAttribute("studentName", savedStudent.getName());

        return "recommendations";
    }
}
