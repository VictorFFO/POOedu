package service;

import model.Aluno;
import model.Curso;
import model.Professor;
import model.Turma;
import repository.AlunoRepository;
import repository.CursoRepository;
import repository.ProfessorRepository;
import repository.TurmaRepository;
import java.util.List;

public class TurmaService {

    private TurmaRepository turmaRepository;
    private ProfessorRepository professorRepository;
    private CursoRepository cursoRepository;
    private AlunoRepository alunoRepository;

    public TurmaService(TurmaRepository turmaRepo, ProfessorRepository profRepo,
                        CursoRepository cursoRepo, AlunoRepository alunoRepo) {
        this.turmaRepository = turmaRepo;
        this.professorRepository = profRepo;
        this.cursoRepository = cursoRepo;
        this.alunoRepository = alunoRepo;
    }

    public Turma criarTurma(String codigo, int registroProfessor, int codigoCurso) {
        Professor professor = professorRepository.buscarPorRegistro(registroProfessor);
        Curso curso = cursoRepository.buscarPorCodigo(codigoCurso);

        if (professor == null || curso == null) {
            throw new IllegalArgumentException("Professor ou curso não encontrado!");
        }

        Turma turma = new Turma(codigo, professor, curso);
        turmaRepository.salvar(turma);
        return turma;
    }

    public void matricularAluno(String codigoTurma, int matriculaAluno) {
        Turma turma = turmaRepository.buscarPorCodigo(codigoTurma);
        Aluno aluno = alunoRepository.buscarPorMatricula(matriculaAluno);

        if (turma == null || aluno == null) {
            throw new IllegalArgumentException("Turma ou aluno não encontrado!");
        }

        turma.addAluno(aluno);
    }

    public List<Turma> listarTurmas() {
        return turmaRepository.listarTodos();
    }
}
