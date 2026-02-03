package ui;

import service.RelatorioService;

import java.util.Scanner;

public class MenuRelatorios {

    private Scanner scanner;
    private RelatorioService relatorioService;

    public MenuRelatorios(Scanner scanner, RelatorioService relatorioService) {
        this.scanner = scanner;
        this.relatorioService = relatorioService;
    }

    public void exibir() {
        int opcao;

        do {
            System.out.println("        MENU RELATÓRIOS       ");

            System.out.println(" 1. Relatório de Aluno        ");
            System.out.println(" 2. Relatório de Professor    ");
            System.out.println(" 3. Relatório de Curso        ");
            System.out.println(" 4. Todos os Alunos           ");
            System.out.println(" 5. Todos os Professores      ");
            System.out.println(" 6. Todos os Cursos           ");
            System.out.println(" 7. Relatório de Turmas       ");
            System.out.println(" 0. Voltar                    ");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch(opcao) {
                case 1 -> gerarRelatorioAluno();
                case 2 -> gerarRelatorioProfessor();
                case 3 -> gerarRelatorioCurso();
                case 4 -> relatorioService.gerarRelatorioTodosAlunos();
                case 5 -> relatorioService.gerarRelatorioTodosProfessores();
                case 6 -> relatorioService.gerarRelatorioTodosCursos();
                case 7 -> relatorioService.gerarRelatorioTurmas();
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida!");
            }

            if (opcao != 0) {
                System.out.println("\nPressione ENTER para continuar...");
                scanner.nextLine();
            }

        } while(opcao != 0);
    }

    private void gerarRelatorioAluno() {
        System.out.print("Digite a matrícula do aluno: ");
        int matricula = scanner.nextInt();
        scanner.nextLine();
        relatorioService.gerarRelatorioAluno(matricula);
    }

    private void gerarRelatorioProfessor() {
        System.out.print("Digite o registro do professor: ");
        int registro = scanner.nextInt();
        scanner.nextLine();
        relatorioService.gerarRelatorioProfessor(registro);
    }

    private void gerarRelatorioCurso() {
        System.out.print("Digite o código do curso: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();
        relatorioService.gerarRelatorioCurso(codigo);
    }
}
