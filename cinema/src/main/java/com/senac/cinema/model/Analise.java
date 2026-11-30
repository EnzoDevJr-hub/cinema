
package com.senac.cinema.model;


public class Analise {
    
      private Long id;
    private Filme filme;
    private String analise;
    private Integer nota;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Filme getFilme() { return filme; }
    public void setFilme(Filme filme) { this.filme = filme; }

    public String getAnalise() { return analise; }
    public void setAnalise(String analise) { this.analise = analise; }

    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }

}
