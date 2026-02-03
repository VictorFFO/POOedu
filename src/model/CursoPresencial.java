package model;

public class CursoPresencial extends Curso {

    private String sala;

    public CursoPresencial(String nomeCurso, int codigo, int cargaHoraria, String sala) {
        super(nomeCurso, codigo, cargaHoraria);
        this.sala = sala;
    }

    @Override
    public void gerarRelatorio() {
        super.gerarRelatorio(); // Chama o relatório básico do pai1
    }


    public String getSala() {
        return sala;
    }
    public void setSala(String sala) {
        this.sala = sala;
    }
}
