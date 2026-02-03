package service;

import model.*;
import repository.AlunoRepository;
import repository.CursoRepository;
import repository.ProfessorRepository;
import repository.TurmaRepository;
import java.util.List;

public class RelatorioService {

    private AlunoRepository alunoRepository;
    private ProfessorRepository professorRepository;
    private CursoRepository cursoRepository;
    private TurmaRepository turmaRepository;

    public RelatorioService(AlunoRepository alunoRepo, ProfessorRepository profRepo, CursoRepository cursoRepo, TurmaRepository turmaRepo) {
        this.alunoRepository = alunoRepo;
        this.professorRepository = profRepo;
        this.cursoRepository = cursoRepo;
        this.turmaRepository = turmaRepo;
    }

    public void gerarRelatorioAluno(int matricula) {
        Aluno aluno = alunoRepository.buscarPorMatricula(matricula);
        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }
        aluno.gerarRelatorio();
    }

    public void gerarRelatorioProfessor(int registro) {
        Professor professor = professorRepository.buscarPorRegistro(registro);
        if (professor == null) {
            System.out.println("Professor não encontrado!");
            return;
        }
        professor.gerarRelatorio();
    }

    public void gerarRelatorioCurso(int codigo) {
        Curso curso = cursoRepository.buscarPorCodigo(codigo);

        if (curso == null) {
            System.out.println("Curso não encontrado!");
            return;
        }

        System.out.println("\n=== RELATÓRIO DO CURSO ===");

        // Dados básicos
        System.out.println("Código: " + curso.getCodigo());
        System.out.println("Nome: " + curso.getNomeCurso());
        System.out.println("Carga Horária: " + curso.getCargaHoraria() + "h");

        // Detecta tipo específico
        if (curso instanceof CursoPresencial) {
            CursoPresencial presencial = (CursoPresencial) curso;
            System.out.println("Tipo: Presencial");
            System.out.println("Sala: " + presencial.getSala());
            System.out.println("Localização: Campus Universitário");

        } else if (curso instanceof CursoEAD) {
            CursoEAD ead = (CursoEAD) curso;
            System.out.println("Tipo: EAD (Ensino a Distância)");
            System.out.println("Plataforma: " + ead.getPlataforma());
            System.out.println("Modalidade: 100% Online");

        } else {
            System.out.println("Tipo: Não especificado");
        }
    }

    public void gerarRelatorioTodosAlunos() {
        List<Aluno> alunos = alunoRepository.listarTodos();
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        System.out.println("\n RELATÓRIO DE TODOS OS ALUNOS ");
        for (Aluno aluno : alunos) {
            aluno.gerarRelatorio();
            System.out.println("-------------------");
        }
    }

    public void gerarRelatorioTodosProfessores() {
        List<Professor> professores = professorRepository.listarTodos();
        if (professores.isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
            return;
        }

        System.out.println("\n RELATÓRIO DE TODOS OS PROFESSORES ");
        for (Professor prof : professores) {
            prof.gerarRelatorio();
            System.out.println("-------------------");
        }
    }

    public void gerarRelatorioTodosCursos() {
        List<Curso> cursos = cursoRepository.listarTodos();
        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
            return;
        }

        System.out.println("\n RELATÓRIO DE TODOS OS CURSOS ");
        for (Curso curso : cursos) {
            curso.gerarRelatorio();
            if (curso instanceof CursoPresencial) {
                CursoPresencial presencial = (CursoPresencial) curso;
                System.out.println("Tipo: Presencial");
                System.out.println("Sala: " + presencial.getSala());
            } else if (curso instanceof CursoEAD) {
                CursoEAD ead = (CursoEAD) curso;
                System.out.println("Tipo: EAD");
                System.out.println("Plataforma: " + ead.getPlataforma());
            } else {
                System.out.println("Tipo: Não especificado");
            }
            System.out.println("-------------------");
        }
    }
    public void gerarRelatorioTurmas() {
        List<Turma> turmas = turmaRepository.listarTodos();
        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
            return;
        }

        System.out.println("\n RELATÓRIO DE TURMAS ");
        for (Turma turma : turmas) {
            turma.mostrarResumo();
            System.out.println("-------------------");
        }
    }
}
