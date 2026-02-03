package model;

public class Aluno extends Usuario implements Autenticacao, Relatorio {

    private int matricula;
    private Curso curso;

    public Aluno(String nome, String login, String senha, int matricula, Curso curso) {
        super(nome, login, senha);
        this.matricula = matricula;
        this.curso = curso;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.getLogin().equals(login) && verificaSenha(senha);
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Relatório do Aluno");
        System.out.println("Nome: " + getNome());
        System.out.println("Matricula: " + matricula);
        System.out.println("Curso: " + curso.getNomeCurso());
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
}

