package br.com.takeFast.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class ThymeleafController {
    
    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("string", null);
        return "login";
    }
}