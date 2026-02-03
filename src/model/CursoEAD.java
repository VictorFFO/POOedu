package model;

public class CursoEAD extends  Curso{

    private String plataforma;

    public CursoEAD(String nomeCurso, int codigo, int cargaHoraria, String plataforma){
        super(nomeCurso, codigo, cargaHoraria);
        this.plataforma = plataforma;
    }

    @Override
    public void gerarRelatorio() {
        super.gerarRelatorio(); // Chama o relatório básico do pai
    }

    public String getPlataforma() {
        return plataforma;
    }
    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

}
