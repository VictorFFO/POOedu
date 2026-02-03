package model;

import java.util.ArrayList;
import java.util.List;

public class Turma {

    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> alunos;
    private List<Avaliacao> avaliacoes;

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.alunos = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
    }

    public void addAluno(Aluno aluno) {
        if (aluno == null){
            throw new IllegalArgumentException("Aluno não pode ser nulo");
        }
        if (!alunos.contains(aluno)) {
            alunos.add(aluno);
        }
        else{
            System.out.println("Aluno já matriculado");
            return;
        }
    }

    public void mostrarResumo() {
        System.out.println("Turma: " + codigo);
        System.out.println("Professor: " + professor.getNome());
        System.out.println("Curso: " + curso.getNomeCurso());
        System.out.println("Alunos matriculados: " + alunos.size());
    }

    public String getCodigo() {
        return codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public Curso getCurso() {
        return curso;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
