package br.com.takeFast.controller;

import br.com.takeFast.service.BabyBeefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/takefast")
public class ThymeleafController {

    @Autowired
    private BabyBeefService babyBeefService;

    @GetMapping("")
    public String home() {
        return "/index";
    }

    @PostMapping("/partner")
    public String partner(@RequestParam(required = true) String partner, @RequestParam(required = true) String user, @RequestParam(required = true) String password) {
        try {
            //TODO (Validating partner, user and password)
            return "/partner/" + partner.toLowerCase();
        } catch (Exception ex) {
            return "//TODO (throw partner or user or password)";
        }
    }

    @GetMapping("/babybeef")
    public String lista() {
        return "/partner/babybeef";
    }

    @GetMapping("/listar")
    public String listaEspecialidade(ModelMap model, @RequestParam(required = true) String specialty) {
        model.addAttribute("listaEspecialidade", babyBeefService.retrieveBabyBeefClient(specialty));
        return "/partner/listaEspecialidade";
    }

    @GetMapping("/lista")
    public String listaBabybeef(ModelMap model) {
        model.addAttribute("listaBabybeef", babyBeefService.retrieveBabyBeefPartner());
        return "/partner/listaBabybeef";
    }
}