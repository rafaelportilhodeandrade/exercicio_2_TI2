package com.projetoTI2;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dao dao = new Dao();

        if (!dao.conectar()) {
            System.out.println("Erro de conexão. Encerrando...");
            sc.close();
            return;
        }

        int opcao;
        do {
            System.out.println("\n===== MENU CRUD =====");
            System.out.println("1 - Listar alunos");
            System.out.println("2 - Inserir aluno");
            System.out.println("3 - Atualizar aluno");
            System.out.println("4 - Excluir aluno");
            System.out.println("5 - Buscar aluno por nome");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1: 
                    Aluno[] lista = dao.getAlunos();
                    if (lista != null && lista.length > 0) {
                        for (Aluno a : lista) {
                            System.out.println(a);
                        }
                    } else {
                        System.out.println("Nenhum aluno encontrado.");
                    }
                    break;

                case 2: 
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    System.out.print("Nota: ");
                    double nota = sc.nextDouble();
                    sc.nextLine();
                    Aluno novoAluno = new Aluno(nome, idade, nota);
                    if (dao.inserirAluno(novoAluno)) {
                        System.out.println("Aluno inserido com sucesso!");
                    } else {
                        System.out.println("Erro ao inserir aluno.");
                    }
                    break;

                case 3: 
                    System.out.print("Nome do aluno a atualizar: ");
                    String nomeAtualizar = sc.nextLine();
                    System.out.print("Nova idade: ");
                    int novaIdade = sc.nextInt();
                    System.out.print("Nova nota: ");
                    double novaNota = sc.nextDouble();
                    sc.nextLine();
                    Aluno atualizarAluno = new Aluno(nomeAtualizar, novaIdade, novaNota);
                    if (dao.atualizarAluno(atualizarAluno)) {
                        System.out.println("Aluno atualizado com sucesso!");
                    } else {
                        System.out.println("Erro ao atualizar aluno.");
                    }
                    break;

                case 4: 
                    System.out.print("Nome do aluno a excluir: ");
                    String nomeExcluir = sc.nextLine();
                    if (dao.excluirAluno(nomeExcluir)) {
                        System.out.println("Aluno excluído com sucesso!");
                    } else {
                        System.out.println("Erro ao excluir aluno.");
                    }
                    break;

                case 5:
                    System.out.print("Nome do aluno: ");
                    String nomeBusca = sc.nextLine();
                    Aluno alunoEncontrado = dao.getAlunoByNome(nomeBusca);
                    if (alunoEncontrado != null) {
                        System.out.println("Aluno encontrado: " + alunoEncontrado);
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 6: 
                    System.out.println("Saindo...");
                    dao.close();
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 6);

        sc.close();
    }
}
