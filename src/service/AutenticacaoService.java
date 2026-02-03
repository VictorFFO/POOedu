package service;

import model.Administrador;
import model.Aluno;
import model.Professor;
import model.Usuario;
import repository.AlunoRepository;
import repository.ProfessorRepository;

public class AutenticacaoService {

    private AlunoRepository alunoRepository;
    private ProfessorRepository professorRepository;

    public AutenticacaoService(AlunoRepository alunoRepo, ProfessorRepository professorRepo) {
        this.alunoRepository = alunoRepo;
        this.professorRepository = professorRepo;
    }


    public Usuario autenticar(String login, String senha) {

        for (Aluno aluno : alunoRepository.listarTodos()) {
            if (aluno.autenticar(login, senha)) {
                System.out.println("Aluno autenticado: " + aluno.getNome());
                return aluno;
            }
        }


        for (Professor professor : professorRepository.listarTodos()) {
            if (professor.autenticar(login, senha)) {
                System.out.println("Professor autenticado: " + professor.getNome());
                return professor;
            }
        }



        System.out.println("Autenticação falhou: login ou senha incorretos");
        return null;
    }

    public String getTipoUsuario(Usuario usuario) {
        if (usuario == null) return "Não autenticado";
        if (usuario instanceof Aluno) return "Aluno";
        if (usuario instanceof Professor) return "Professor";
        if (usuario instanceof Administrador) return "Administrador";
        return "Tipo desconhecido";
    }
}
