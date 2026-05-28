package com.sms.controller;

import com.sms.entity.Student;
import com.sms.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/")
    public String homePage(Model model) {

        model.addAttribute(
                "students",
                service.getAllStudents()
        );

        return "index";
    }

    @GetMapping("/add")
    public String addStudentPage(Model model) {

        model.addAttribute(
                "student",
                new Student()
        );

        return "add-student";
    }

    @PostMapping("/save")
    public String saveStudent(
            @ModelAttribute Student student) {

        service.saveStudent(student);

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editStudent(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "student",
                service.getStudentById(id)
        );

        return "update-student";
    }

    @PostMapping("/update")
    public String updateStudent(
            @ModelAttribute Student student) {

        service.saveStudent(student);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(
            @PathVariable Long id) {

        service.deleteStudent(id);

        return "redirect:/";
    }
}
