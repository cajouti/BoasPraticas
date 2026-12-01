package br.com.etec.BoasPraticas.controller;

import br.com.etec.BoasPraticas.model.Conceito;
import br.com.etec.BoasPraticas.repository.ConceitoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PaginaController {

    @Autowired
    private ConceitoRepository repository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/arquitetura")
    public String arquitetura() {
        return "arquitetura";
    }

    @GetMapping("/pratica")
    public String pratica(Model model) {
        model.addAttribute("listaConceitos", repository.findAll());
        model.addAttribute("novoConceito", new Conceito());
        return "pratica";
    }

    @PostMapping("/salvar-conceito")
    public String salvarConceito(Conceito conceito) {
        repository.save(conceito);
        return "redirect:/pratica";
    }
}
