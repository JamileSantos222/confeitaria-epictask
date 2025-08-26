package br.com.etecia.epictask.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import br.com.etecia.epictask.model.Produto;

@Controller
public class ConfeitariaController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("titulo", "Bem-vindo à Confeitaria Doce Sabor");

        var produtos = List.of(
            new Produto("Bolo de Chocolate", "Bolo fofinho com cobertura de chocolate", 50.0),
            new Produto("Torta de Morango", "Torta com creme e morangos frescos", 65.0)
        );

        model.addAttribute("produtos", produtos);
        return "index";
    }

    @GetMapping("/produtos")
    public String produtos(Model model) {
        model.addAttribute("titulo", "Nossos Produtos");

        var produtos = List.of(
            new Produto("Bolo Red Velvet", "Delicioso bolo com cobertura de cream cheese", 85.0),
            new Produto("Cheesecake", "Tradicional cheesecake com calda de frutas vermelhas", 70.0),
            new Produto("Brownie", "Brownie de chocolate meio amargo", 15.0),
            new Produto("Brigadeiro Gourmet", "Brigadeiro de colher com chocolate belga", 12.0)
        );

        model.addAttribute("produtos", produtos);
        return "produtos"; // conecta com produtos.html
    }
}
