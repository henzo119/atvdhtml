package com.example.atv_mysql_front_end.controller;


import com.example.atv_mysql_front_end.model.usuario;
import org.springframework.ui.Model;
import com.example.atv_mysql_front_end.service.usuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class usuarioController {

    private final usuarioService service;
    @GetMapping("/")

    public String listar(Model model){

        model.addAttribute("usuarios", service.listar());

        return "lista";
    }

    @GetMapping("/novo")
    public  String novo(Model model){

        model.addAttribute("usuario", new usuario());
        return "form";
    }

    @PostMapping("/salvar")
    public String salvar(usuario usuarioo) {
        service.salvar(usuarioo);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        usuario usuarioo = service.buscar(id);
        model.addAttribute("usuario", usuarioo);
        return "form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {

        service.excluir(id);

        return "redirect:/";
    }
}
