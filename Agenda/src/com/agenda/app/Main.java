package com.agenda.app;

import com.agenda.model.*;
import com.agenda.service.Agenda;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1- Adicionar  2- Listar  3- Buscar  4- Editar  5- Remover  0- Sair");
            System.out.print("Opção: ");
            String op = sc.nextLine().trim();
            if (op.equals("0")) break;

            switch (op) {
                case "1": // adicionar
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("É pessoal (p) ou profissional (r)? ");
                    String tipo = sc.nextLine();
                    Contato c;
                    if (tipo.equalsIgnoreCase("p")) {
                        System.out.print("Data de aniversário (YYYY-MM-DD) ou vazio: ");
                        String d = sc.nextLine();
                        LocalDate data = d.isBlank() ? null : LocalDate.parse(d);
                        c = new ContatoPessoal(nome, data);
                    } else {
                        System.out.print("Empresa: ");
                        String empresa = sc.nextLine();
                        System.out.print("Cargo: ");
                        String cargo = sc.nextLine();
                        c = new ContatoProfissional(nome, empresa, cargo);
                    }
                    System.out.print("Telefone (ou vazio): ");
                    String tel = sc.nextLine();
                    if (!tel.isBlank()) c.adicionarTelefone(tel);
                    System.out.print("Email (ou vazio): ");
                    String email = sc.nextLine();
                    if (!email.isBlank()) c.adicionarEmail(email);
                    System.out.print("Rua (ou vazio): ");
                    String rua = sc.nextLine();
                    if (!rua.isBlank()) {
                        System.out.print("Cidade: ");
                        String cidade = sc.nextLine();
                        System.out.print("Estado: ");
                        String estado = sc.nextLine();
                        System.out.print("CEP: ");
                        String cep = sc.nextLine();
                        c.setEndereco(new Endereco(rua, cidade, estado, cep));
                    }
                    agenda.adicionarContato(c);
                    System.out.println("Contato adicionado.");
                    break;

                case "2": // listar
                    List<Contato> todos = agenda.listarTodos();
                    if (todos.isEmpty()) {
                        System.out.println("Agenda vazia.");
                    } else {
                        todos.forEach(ct -> {
                            System.out.println("----------");
                            System.out.println(ct);
                        });
                    }
                    break;

                case "3": // buscar
                    System.out.print("Buscar por (1) Nome ou (2) Email? ");
                    String b = sc.nextLine();
                    if (b.equals("1")) {
                        System.out.print("Nome: ");
                        String nm = sc.nextLine();
                        agenda.buscarPorNome(nm).forEach(System.out::println);
                    } else {
                        System.out.print("Email: ");
                        String em = sc.nextLine();
                        agenda.buscarPorEmail(em).forEach(System.out::println);
                    }
                    break;

                case "4": // editar (exemplo simples: recriar contato)
                    System.out.print("Nome do contato a editar: ");
                    String antigo = sc.nextLine();
                    List<Contato> encontrados = agenda.buscarPorNome(antigo);
                    if (encontrados.isEmpty()) {
                        System.out.println("Não encontrado.");
                    } else {
                        // pega o primeiro encontrado como exemplo
                        Contato original = encontrados.get(0);
                        System.out.println("Contato atual:\n" + original);
                        System.out.print("Novo nome (ou vazio para manter): ");
                        String nn = sc.nextLine();
                        if (!nn.isBlank()) original.setNome(nn);
                        System.out.print("Adicionar telefone (ou vazio): ");
                        String nt = sc.nextLine();
                        if (!nt.isBlank()) original.adicionarTelefone(nt);
                        System.out.print("Adicionar email (ou vazio): ");
                        String ne = sc.nextLine();
                        if (!ne.isBlank()) original.adicionarEmail(ne);
                        // salva substituindo
                        agenda.editarContato(encontrados.get(0).getNome(), original);
                        System.out.println("Contato editado.");
                    }
                    break;

                case "5": // remover
                    System.out.print("Nome do contato a remover: ");
                    String rnome = sc.nextLine();
                    boolean ok = agenda.removerContatoPorNome(rnome);
                    System.out.println(ok ? "Removido." : "Não encontrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }
        sc.close();
        System.out.println("Encerrando.");
    }
}
