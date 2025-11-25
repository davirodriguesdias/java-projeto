package com.agenda.service;

import com.agenda.model.Contato;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class Agenda {

    private List<Contato> contatos;

    public Agenda() {
        contatos = new ArrayList<>();
    }

    public void adicionarContato(Contato c) {
        contatos.add(c);
    }

    public boolean removerContatoPorNome(String nome) {
        return contatos.removeIf(c -> c.getNome().equalsIgnoreCase(nome));
    }

    public List<Contato> buscarPorNome(String nome) {
        String termo = nome.toLowerCase();
        return contatos.stream()
                .filter(c -> c.getNome().toLowerCase().contains(termo))
                .collect(Collectors.toList());
    }

    //pausado aqui

    public List<Contato> buscarPorEmail(String email) {
        String termo = email.toLowerCase();
        return contatos.stream()
                .filter(c -> c.getEmails().stream().anyMatch(e -> e.toLowerCase().contains(termo)))
                .collect(Collectors.toList());
    }

    public List<Contato> listarTodos() {
        return new ArrayList<>(contatos);
    }

    
    public boolean editarContato(String nomeBusca, Contato novoDados) {
        for (int i = 0; i < contatos.size(); i++) {
            if (contatos.get(i).getNome().equalsIgnoreCase(nomeBusca)) {
                contatos.set(i, novoDados);
                return true;
            }
        }
        return false;
    }
}
