package model;

public class Avaliacao {

    private int id;
    private double nota;
    private String descricao;
    private Aluno aluno;

    public Avaliacao(String descricao, Aluno aluno) {
        this.descricao = descricao;
        this.aluno = aluno;
        this.nota = -1;
    }

    public void atribuirNota(double valor) {
        if (valor < 0 || valor > 10) {
            throw new IllegalArgumentException("Nota deve ser entre 0 e 10");
        }
        else {
            this.nota = valor;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getNota() {
        return nota;
    }
    public String getDescricao() {
        return descricao;
    }
    public Aluno getAluno() {
        return aluno;
    }

    public boolean notaAtribuida() {
        return nota >= 0;
    }

}
