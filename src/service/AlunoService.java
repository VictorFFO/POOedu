package service;

import model.Aluno;
import model.Curso;
import repository.AlunoRepository;
import repository.CursoRepository;
import java.util.List;

public class AlunoService {

    private AlunoRepository alunoRepository;
    private CursoRepository cursoRepository;

    public AlunoService(AlunoRepository alunoRepository, CursoRepository cursoRepository) {
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }

    public Aluno cadastrarAluno(String nome, String login, String senha, int codigoCurso) {
        Curso curso = cursoRepository.buscarPorCodigo(codigoCurso);
        if (curso == null) {
            throw new IllegalArgumentException("Curso não encontrado!");
        }

        Aluno aluno = new Aluno(nome, login, senha, 0, curso);
        alunoRepository.salvar(aluno);
        return aluno;
    }

    public List<Aluno> listarAlunos() {
        return alunoRepository.listarTodos();
    }
}
