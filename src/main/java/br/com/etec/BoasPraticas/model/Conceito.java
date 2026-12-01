package br.com.etec.BoasPraticas.model;

import jakarta.persistence.*;

@Entity
public class Conceito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String categoria; // Ex: POO, Clean Code, MER, API

    @Column(length = 500)
    private String descricao;

    // Getters e Setters (Obrigatórios para o Spring e Thymeleaf)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}
