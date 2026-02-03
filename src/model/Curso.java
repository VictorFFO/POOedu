package model;

public abstract class Curso implements Relatorio {

    private String nomeCurso;
    private int codigo;
    private int cargaHoraria;

    public Curso(String nomeCurso, int codigo, int cargaHoraria) {
        this.nomeCurso = nomeCurso;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Relatório do Curso");
        System.out.println("Nome do curso: " + getNomeCurso());
        System.out.println("Codigo do curso: " + codigo);
        System.out.println("Carga horária do curso: " + cargaHoraria);
    }

    public String getNomeCurso()
    {
        return nomeCurso;
    }

    public void setNome(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
}
