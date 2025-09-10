package com.jocca.eventcontrol.domain;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "bloco")
public class Bloco {
    @Id
    private long id;
    private Instant inicio;
    private Instant fim;

    public Bloco(){}

    public Bloco(Instant inicio, Instant fim) {
        this.inicio = inicio;
        this.fim = fim;
    }

    @ManyToOne
    @JoinColumn(name = "atividade_id")
    private Atividade atividade;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Instant getInicio() {
        return inicio;
    }

    public void setInicio(Instant inicio) {
        this.inicio = inicio;
    }

    public Instant getFim() {
        return fim;
    }

    public void setFim(Instant fim) {
        this.fim = fim;
    }
}
