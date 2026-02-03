package ui;

import service.AvaliacaoService;

import java.util.Scanner;

public class MenuAvaliacoes {

    private Scanner scanner;
    private AvaliacaoService avaliacaoService;

    public MenuAvaliacoes(Scanner scanner, AvaliacaoService avaliacaoService) {
        this.scanner = scanner;
        this.avaliacaoService = avaliacaoService;
    }

    public void exibir() {
        int opcao;

        do {
            System.out.println("\n=== REGISTRAR AVALIAÇÕES ===");
            System.out.println("1. Registrar Nova Avaliação");
            System.out.println("2. Consultar Notas do Aluno");
            System.out.println("3. Listar Todas as Avaliações");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1 -> registrarAvaliacao();
                case 2 -> consultarNotasAluno();
                case 3 -> listarTodasAvaliacoes();
            }

        } while(opcao != 0);
    }

    private void registrarAvaliacao() {
        System.out.println("\n--- REGISTRAR AVALIAÇÃO ---");
        System.out.print("Código da Turma: ");
        String codigoTurma = scanner.nextLine();
        System.out.print("Matrícula do Aluno: ");
        int matriculaAluno = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Descrição da Avaliação: ");
        String descricao = scanner.nextLine();
        System.out.print("Nota (0 a 10): ");
        double nota = scanner.nextDouble();
        scanner.nextLine();

        try {
            avaliacaoService.registrarAvaliacao(codigoTurma, matriculaAluno, descricao, nota);
            System.out.println("Avaliação registrada com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void consultarNotasAluno() {
        System.out.print("Matrícula do Aluno: ");
        int matricula = scanner.nextInt();
        scanner.nextLine();

        try {
            avaliacaoService.consultarNotasAluno(matricula);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarTodasAvaliacoes() {
        System.out.println("\n--- TODAS AS AVALIAÇÕES ---");
        try {
            avaliacaoService.listarTodasAvaliacoes();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
