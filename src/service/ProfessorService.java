package service;

import model.Curso;
import model.Professor;
import repository.CursoRepository;
import repository.ProfessorRepository;

import java.util.List;

public class ProfessorService {

    private ProfessorRepository professorRepository;
    private CursoRepository cursoRepository;

    public ProfessorService(ProfessorRepository ProfessorRepository, CursoRepository cursoRepository) {
        this.professorRepository = ProfessorRepository;
        this.cursoRepository = cursoRepository;
    }

    public Professor cadastrarProfessor(String nome, String login, String senha, String especialidade, int codigoCurso) {
        Curso curso = cursoRepository.buscarPorCodigo(codigoCurso);
        if (curso == null) {
            throw new IllegalArgumentException("Curso não encontrado!");
        }

        Professor professor = new Professor(nome, login, senha, especialidade, 0, curso);
        professorRepository.salvar(professor);
        return professor;
    }

    public List<Professor> listarProfessores() {
        return professorRepository.listarTodos();
    }

    public Professor buscarProfessor(int registro) {
        return professorRepository.buscarPorRegistro(registro);
    }
}
