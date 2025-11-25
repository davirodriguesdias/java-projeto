package com.agenda.model;

import java.util.ArrayList;
import java.util.List;

public class Contato {
    private String nome;
    private List<String> telefones;
    private List<String> emails;
    private Endereco endereco;

    public Contato(String nome) {
        this.nome = nome;
        this.telefones = new ArrayList<>();
        this.emails = new ArrayList<>();

     }

    public String getNome() { 
        return nome; 
    }
    public void setNome(String nome) { 
        this.nome = nome; 
    }
    public List<String> getTelefones() {
         return telefones; 
        }
    public List<String> getEmails() { 
        return emails; 
    }
    public Endereco getEndereco() { 
        return endereco; 
    }
    public void setEndereco(Endereco endereco) { 
        this.endereco = endereco; 
    }

    public void adicionarTelefone(String tel) {
        if (tel != null && !tel.isBlank()) {
        telefones.add(tel);
        }
    }

    public void adicionarEmail(String email) {
        if (email != null && !email.isBlank()){
            emails.add(email);
        } 
    }

    public String toString() {
        return "Nome: " + nome + "\nTelefones: " + telefones + "\nEmails: " + emails + "\nEndereço: " + (endereco != null ? endereco.toString() : "Não informado");
    }
 

}
