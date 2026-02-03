package ui;

import model.Curso;
import service.AlunoService;
import service.CursoService;
import service.ProfessorService;
import java.util.Scanner;

public class MenuCadastros {

    private Scanner scanner;
    private AlunoService alunoService;
    private ProfessorService professorService;
    private CursoService cursoService;

    public MenuCadastros(Scanner scanner, AlunoService alunoService, ProfessorService professorService, CursoService cursoService) {
        this.scanner = scanner;
        this.alunoService = alunoService;
        this.professorService = professorService;
        this.cursoService = cursoService;
    }

    public void exibir() {
        int opcao;

        do {
            System.out.println("\n=== CADASTROS ===");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Cadastrar Professor");
            System.out.println("3. Cadastrar Curso");
            System.out.println("4. Listar Alunos");
            System.out.println("5. Listar Professores");
            System.out.println("6. Listar Cursos");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1 -> cadastrarAluno();
                case 2 -> cadastrarProfessor();
                case 3 -> cadastrarCurso();
                case 4 -> listarAlunos();
                case 5 -> listarProfessores();
                case 6 -> listarCursos();

            }

        } while(opcao != 0);
    }

    private void cadastrarAluno() {
        System.out.println("\n--- CADASTRO DE ALUNO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        System.out.print("Código do Curso: ");
        int codigoCurso = scanner.nextInt();
        scanner.nextLine();

        try {
            alunoService.cadastrarAluno(nome, login, senha, codigoCurso);
            System.out.println("Aluno cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarAlunos() {
        System.out.println("\n--- LISTA DE ALUNOS ---");
        alunoService.listarAlunos().forEach(aluno -> {
            System.out.println("Matrícula: " + aluno.getMatricula() + " | Nome: " + aluno.getNome());
        });
    }

    private void cadastrarProfessor() {
        System.out.println("\n--- CADASTRO DE PROFESSOR ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = scanner.nextLine();
        System.out.print("Código do Curso: ");
        int codigoCurso = scanner.nextInt();
        scanner.nextLine();

        try {
            professorService.cadastrarProfessor(nome, login, senha, especialidade, codigoCurso);
            System.out.println("Professor cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarProfessores() {
        System.out.println("\n--- LISTA DE PROFESSORES ---");
        professorService.listarProfessores().forEach(professor -> {
            System.out.println("Registo: " + professor.getRegistro() + " | Nome: " + professor.getNome());
        });
    }

    private void cadastrarCurso() {
        System.out.println("\n--- CADASTRO DE CURSO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Carga horária: ");
        int cargaHoraria = scanner.nextInt();
        String tipo = "";
        scanner.nextLine();
        while (!tipo.equals("1") && !tipo.equals("2")) {
            System.out.println("\nTipo do curso:");
            System.out.println("1. Presencial");
            System.out.println("2. EAD (Ensino a Distância)");
            System.out.print("Escolha (1 ou 2): ");
            tipo = scanner.nextLine();

            if (!tipo.equals("1") && !tipo.equals("2")) {
                System.out.println("Opção inválida! Digite 1 ou 2.");
            }
        }
        String informacao;
        if (tipo.equals("1")) {
            // Presencial
            System.out.print("Sala: ");
            informacao = scanner.nextLine();

            try {
                Curso curso = cursoService.cadastrarCurso(nome, cargaHoraria, "presencial", informacao);
                System.out.println("Curso PRESENCIAL cadastrado com sucesso!");
                System.out.println("   Código: " + curso.getCodigo());
                System.out.println("   Sala: " + informacao);
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } else {
            // EAD
            System.out.print("Plataforma (ex: Moodle, Google Classroom): ");
            informacao = scanner.nextLine();

            try {
                Curso curso = cursoService.cadastrarCurso(nome, cargaHoraria, "ead", informacao);
                System.out.println("Curso EAD cadastrado com sucesso!");
                System.out.println("   Código: " + curso.getCodigo());
                System.out.println("   Plataforma: " + informacao);
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        scanner.nextLine();

        try {
            cursoService.cadastrarCurso(nome, cargaHoraria, tipo, informacao);
            System.out.println("Curso cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarCursos() {
        System.out.println("\n--- LISTA DE CURSOS ---");
        cursoService.listarCursosComTipo();

    }
}
