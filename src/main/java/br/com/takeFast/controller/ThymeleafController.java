package br.com.takeFast.controller;

import br.com.takeFast.model.BabyBeef;
import br.com.takeFast.service.BabyBeefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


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
            return "/babybeef/" + partner.toLowerCase();
        } catch (Exception ex) {
            return "//TODO (throw partner or user or password)";
        }
    }

    @GetMapping("/babybeef")
    public String lista() {
        return "/babybeef/babybeef";
    }

    @GetMapping("/listar")
    public String listaEspecialidade(ModelMap model, @RequestParam(required = true) String specialty, @RequestParam(required = false) String disponibility, Pageable pageable) {
        model.addAttribute("listaEspecialidade", babyBeefService.retrieveBabyBeefClient(specialty, disponibility, pageable));
        return "/babybeef/listaEspecialidade";
    }

    @GetMapping("/lista")
    public String listaBabybeef(ModelMap model, @PageableDefault(sort = "value", direction = Sort.Direction.ASC, page = 0, size = 100) Pageable pageable) {
        model.addAttribute("listaBabybeef", babyBeefService.retrieveBabyBeefPartner(pageable));
        return "/babybeef/listaBabybeef";
    }

    @GetMapping("/cadastro")
    public String cadastro(BabyBeef babyBeef) {

        return "/babybeef/cadastrar";
    }

    @PostMapping("/salvar")
    public String salvar(BabyBeef babyBeef, RedirectAttributes attr, BindingResult result) {
        try {
            babyBeefService.createBabyBeef(babyBeef);
            attr.addFlashAttribute("successCadastro", "Cadastrado com sucesso.");
            return "redirect:/takefast/cadastro";
        } catch (Exception ex) {
            attr.addFlashAttribute("failCadastro", "Erro! Verifique se Nome(Em branco ou entre 3-45 caracteres) ou Valor esteja inserido corretamente.");
            return "redirect:/takefast/cadastro";
        }
    }

    @GetMapping("/atualizar")
    public String atualizar(
            BabyBeef babyBeef,
            ModelMap model,
            @PageableDefault(sort = "value", direction = Sort.Direction.ASC, page = 0, size = 100) Pageable pageable) {

        model.addAttribute("listaBabybeef", babyBeefService.retrieveBabyBeefPartner(pageable));
        return "/babybeef/atualizar";
    }


    @PostMapping("/update/disponibility")
    public String atualizarDisponibilidade(@RequestParam(required = true) String name, @RequestParam(required = true) String disponibility, RedirectAttributes attr) {
        try {
            if (babyBeefService.updateDisponibilityBabyBeef(name, disponibility) == HttpStatus.NOT_FOUND) {
                attr.addFlashAttribute("failDisponibility", "Item não encontrado para ser atualizado.");
                return "redirect:/takefast/atualizar";
            }
            ;
            attr.addFlashAttribute("successDisponibility", "Atualizado com sucesso.");
            return "redirect:/takefast/atualizar";
        } catch (Exception ex) {
            attr.addFlashAttribute("failDisponibility", "Item não atualizado.");
            return "redirect:/takefast/atualizar";
        }
    }

    @PostMapping("/update/value")
    public String atualizarValor(@RequestParam(required = true) Double value, @RequestParam(required = true) String name, RedirectAttributes attr) {
        try {
            if (babyBeefService.updateValueBabyBeef(value, name) == HttpStatus.NOT_FOUND) {
                attr.addFlashAttribute("failValue", "Item não encontrado para ser atualizado.");
                return "redirect:/takefast/atualizar";
            }
            ;
            attr.addFlashAttribute("successValue", "Atualizado com sucesso.");
            return "redirect:/takefast/atualizar";
        } catch (Exception ex) {
            attr.addFlashAttribute("failValue", "Item não atualizado.");
            return "redirect:/takefast/atualizar";
        }
    }

    @GetMapping("/excluir")
    public String excluir(
            BabyBeef babyBeef,
            ModelMap model,
            @PageableDefault(sort = "value", direction = Sort.Direction.ASC, page = 0, size = 100) Pageable pageable) {

        model.addAttribute("listaBabybeef", babyBeefService.retrieveBabyBeefPartner(pageable));
        return "/babybeef/excluir";
    }

    @PostMapping("/excluir/item")
    public String excluirItem(@RequestParam(required = true) String name, RedirectAttributes attr) {
        try {
            if (babyBeefService.excluirItem(name) == HttpStatus.NOT_FOUND) {
                attr.addFlashAttribute("failDelete", "Item não encontrado para ser excluído.");
                return "redirect:/takefast/excluir";
            };
            attr.addFlashAttribute("successDelete", "Excluído com sucesso.");
            return "redirect:/takefast/excluir";
        } catch (Exception ex) {
            attr.addFlashAttribute("failDelete", "Item não excluído.");
            return "redirect:/takefast/excluir";
        }
    }
}