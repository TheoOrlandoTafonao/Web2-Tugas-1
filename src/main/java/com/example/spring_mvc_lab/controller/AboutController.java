package com.example.spring_mvc_lab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("textHello", "Hello Theo from about page");
        model.addAttribute("tempatTanggalLahir", "Jakarta, 1 Feb 2000");
        model.addAttribute("email", "theoorlandot@gmail.com");
        model.addAttribute("noTelepon", "082260441804");
        model.addAttribute("pendidikan", "S1 Teknik Informatika");
        model.addAttribute("hobi", "Futsal");

        return "about";
    }
}

