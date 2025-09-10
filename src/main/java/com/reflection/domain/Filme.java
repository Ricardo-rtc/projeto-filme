package com.reflection.domain;

import java.time.LocalDate;

/**
 * Entidade de domínio representando um Filme
 */
public class Filme {
    private Long id;
    private String titulo;
    private String diretor;
    private Integer anoLancamento;
    private String genero;
    private Double nota;
    private LocalDate dataEstreia;
    private String senhaInterna;
    private Boolean ativo;

    public Filme() {}

    public Filme(Long id, String titulo, String diretor, Integer anoLancamento, 
                 String genero, Double nota, LocalDate dataEstreia, String senhaInterna, Boolean ativo) {
        this.id = id;
        this.titulo = titulo;
        this.diretor = diretor;
        this.anoLancamento = anoLancamento;
        this.genero = genero;
        this.nota = nota;
        this.dataEstreia = dataEstreia;
        this.senhaInterna = senhaInterna;
        this.ativo = ativo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    public LocalDate getDataEstreia() {
        return dataEstreia;
    }

    public void setDataEstreia(LocalDate dataEstreia) {
        this.dataEstreia = dataEstreia;
    }

    public String getSenhaInterna() {
        return senhaInterna;
    }

    public void setSenhaInterna(String senhaInterna) {
        this.senhaInterna = senhaInterna;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}