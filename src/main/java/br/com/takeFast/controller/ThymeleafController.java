package br.com.takeFast.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class ThymeleafController {

    @GetMapping("/home")
    public String home() {
        return "home";
    }
}