package br.com.takeFast.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/takefast")
public class ThymeleafController {

    @GetMapping("")
    public String home() {
        return "/index";
    }

    @GetMapping("/partner")
    public String partner() {
        try {
            //TODO (Validating partner)
            String partner = "babybeef";
            return "/partner/" + partner;
        } catch (Exception ex) {
            return "//TODO (throw partner not found)";
        }
    }
}