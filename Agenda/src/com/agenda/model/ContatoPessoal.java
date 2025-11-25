package com.agenda.model;

import java.time.LocalDate;

public class ContatoPessoal extends Contato {
    private LocalDate dataAniversario;

    public ContatoPessoal(String nome, LocalDate dataAniversario) {
        super(nome);
        this.dataAniversario = dataAniversario;
    }

    public LocalDate getDataAniversario() { 
        return dataAniversario; 
    }
    public void setDataAniversario(LocalDate d) { 
        this.dataAniversario = d; 
    }


    public String toString() {
        return super.toString() + "\nAniversário: " + (dataAniversario != null ? dataAniversario.toString() : "Não informado");
    }
}