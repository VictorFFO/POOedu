package ui;

import service.TurmaService;
import java.util.Scanner;

public class MenuTurmas {

    private Scanner scanner;
    private TurmaService turmaService;

    public MenuTurmas(Scanner scanner, TurmaService turmaService) {
        this.scanner = scanner;
        this.turmaService = turmaService;
    }

    public void exibir() {
        int opcao;

        do {
            System.out.println("\n=== GERENCIAR TURMAS ===");
            System.out.println("1. Criar Turma");
            System.out.println("2. Matricular Aluno em Turma");
            System.out.println("3. Listar Todas as Turmas");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1 -> criarTurma();
                case 2 -> matricularAluno();
                case 3 -> listarTurmas();
            }

        } while(opcao != 0);
    }

    private void criarTurma() {
        System.out.println("\n--- CRIAR TURMA ---");
        System.out.print("Código da Turma: ");
        String codigo = scanner.nextLine();
        System.out.print("Registro do Professor: ");
        int registroProf = scanner.nextInt();
        System.out.print("Código do Curso: ");
        int codigoCurso = scanner.nextInt();
        scanner.nextLine();

        try {
            turmaService.criarTurma(codigo, registroProf, codigoCurso);
            System.out.println("Turma criada com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void matricularAluno() {
        System.out.println("\n--- MATRICULAR ALUNO ---");
        System.out.print("Código da Turma: ");
        String codigoTurma = scanner.nextLine();
        System.out.print("Matrícula do Aluno: ");
        int matricula = scanner.nextInt();
        scanner.nextLine();

        try {
            turmaService.matricularAluno(codigoTurma, matricula);
            System.out.println("Aluno matriculado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarTurmas() {
        System.out.println("\n--- LISTA DE TURMAS ---");
        turmaService.listarTurmas().forEach(turma -> {
            System.out.println("Turma: " + turma.getCodigo() +
                    " | Professor: " + turma.getProfessor().getNome() +
                    " | Alunos: " + turma.getAlunos().size());
        });
    }
}
