package br.com.etecia.epictask.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.com.etecia.epictask.model.Produto;
import br.com.etecia.epictask.model.repository.ProdutoRepository;

@Controller
public class ConfeitariaController {

    @Autowired
    private ProdutoRepository produtoRepo;

    // Página inicial com produtos do banco
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("titulo", "Bem-vindo à Confeitaria Doce Sabor");

        model.addAttribute("produtos", produtoRepo.findAll());
        return "index";
    }

    // Página
    @GetMapping("/produtos")
    public String produtos(Model model) {
        model.addAttribute("titulo", "Nossos Produtos");
        model.addAttribute("produtos", produtoRepo.findAll());
        return "produtos";
    }

    //  formulário de cadastro
    @GetMapping("/produtos/form")
    public String exibirFormulario(Model model) {
        model.addAttribute("produto", new Produto());
        return "form";
    }

    // Salvar novo produto
    @PostMapping("/produtos/salvar")
    public String salvarProduto(@ModelAttribute Produto produto) {
        produtoRepo.save(produto);
        return "redirect:/";
    }
}
