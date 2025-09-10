package com.jocca.eventcontrol.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name = "categoria")
public class Categoria {
    @Id
    private long id;
    private String descricao;

    public Categoria(){};

    public Categoria(String descricao) {
        this.descricao = descricao;
    }

    @OneToMany(mappedBy = "categoria")
    private List<Atividade> atividades;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
