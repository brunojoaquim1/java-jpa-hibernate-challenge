package com.jocca.eventcontrol.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "atividade")
public class Atividade {
    @Id
    private long Id;
    private String nome;
    private String descricao;
    private double preco;

    //Muitos-para-muitos da classe atividades para a classe participantes
    @ManyToMany
    @JoinTable(
        name = "atividades_participantes",
        joinColumns = @JoinColumn(name = "atividade_id"),
        inverseJoinColumns = @JoinColumn(name = "participantes_id")
    )
    private Set<Participante> participantes = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @OneToMany(mappedBy = "atividade")
    private List<Bloco> blocos = new ArrayList<>();



    public Atividade(){}

    public Atividade(double preco, String descricao, String nome) {
        this.preco = preco;
        this.descricao = descricao;
        this.nome = nome;
    }

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
