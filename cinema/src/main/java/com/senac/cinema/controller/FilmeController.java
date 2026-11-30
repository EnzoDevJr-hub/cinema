/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senac.cinema.controller;

import com.senac.cinema.model.Analise;
import com.senac.cinema.model.Filme;
import com.senac.cinema.service.FilmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FilmeController {
     @Autowired
    private FilmeService filmeService;

    
    @GetMapping("/")
    public String inicio() {
        return "redirect:/filmes";
    }

    
    @GetMapping("/filmes")
    public String listar(Model model) {
        model.addAttribute("filmes", filmeService.listar());
        return "lista";
    }

   
    @GetMapping("/filmes/novo")
    public String novo(Model model) {
        model.addAttribute("filme", new Filme());
        return "cadastro";
    }

   
    @PostMapping("/filmes/salvar")
    public String salvar(@ModelAttribute Filme filme) {
        filmeService.salvar(filme);
        return "redirect:/filmes";
    }

   
    @GetMapping("/filmes/{id}")
    public String detalhes(@PathVariable Long id, Model model) {
        Filme filme = filmeService.buscarPorId(id);
        if (filme == null) {
            return "redirect:/filmes";
        }
        model.addAttribute("filme", filme);
        model.addAttribute("novaAnalise", new Analise());
        return "detalhes";
    }

   
    @PostMapping("/filmes/{id}/analises")
    public String adicionarAnalise(@PathVariable Long id,
                                   @ModelAttribute("novaAnalise") Analise analise) {
        filmeService.adicionarAnalise(id, analise);
        return "redirect:/filmes/" + id;
    }
}