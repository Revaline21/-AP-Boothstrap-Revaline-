package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {

    @GetMapping("/")
    public String showProfile(Model model) {
        // Membuat objek dari model class
        Student student = new Student("Repa", "Informatika", 4.0);
        
        // Mengirim data ke HTML (index.html)
        model.addAttribute("student", student);
        return "Index";
    }
}