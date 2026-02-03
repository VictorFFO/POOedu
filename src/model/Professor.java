package model;

public class Professor extends Usuario implements Autenticacao, Relatorio {

    private String especialidade;
    private int registro;

    public Professor(String nome, String login, String senha, String especialidade, int registro, Curso curso) {
        super(nome, login, senha);
        this.especialidade = especialidade;
        this.registro = registro;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.getLogin().equals(login) && verificaSenha(senha);
    }

    @Override
    public void gerarRelatorio(){
        System.out.println("Relatório do Professor");
        System.out.println("Nome: " + getNome());
        System.out.println("Registro: " + registro);
        System.out.println("Especialidade: " + especialidade);
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public int getRegistro() {
        return registro;
    }

    public void setRegistro(int registro) {
        this.registro = registro;
    }
}
