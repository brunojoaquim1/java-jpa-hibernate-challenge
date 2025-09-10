package com.jocca.eventcontrol.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "participante")
public class Participante {
    @Id
    private long id;
    private String nome;
    private String email;

    public Participante (){}

    public Participante(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    @ManyToMany(mappedBy = "participantes")
    private Set<Atividade> atividades = new HashSet<>();


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


}
