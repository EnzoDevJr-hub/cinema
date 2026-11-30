package com.senac.cinema.service;

import com.senac.cinema.model.Analise;
import com.senac.cinema.model.Filme;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FilmeService {
    
    private final List<Filme> filmes = new ArrayList<>();
    private Long proximoIdFilme = 1L;
    private Long proximoIdAnalise = 1L;

    public List<Filme> listar() {
        return filmes;
    }

    public void salvar(Filme filme) {
        filme.setId(proximoIdFilme++);
        filmes.add(filme);
    }

    public Filme buscarPorId(Long id) {
        for (Filme f : filmes) {
            if (f.getId().equals(id)) {
                return f;
            }
        }
        return null;
    }

    public void adicionarAnalise(Long filmeId, Analise analise) {
        Filme filme = buscarPorId(filmeId);
        if (filme != null) {
            analise.setId(proximoIdAnalise++);
            analise.setFilme(filme);
            filme.getAnalises().add(analise);
        }
    }
}

