package model;

public abstract class Usuario {

    private String nome;
    private String login;
    private String senha;

    public Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = hashSenha(senha);
    }

    public abstract boolean autenticar(String login, String senha);

    public String getNome() {
        return nome;
    }

    public String getLogin() {
        return login;
    }

    protected boolean verificaSenha(String senha) {
        return this.senha.equals(hashSenha(senha));
    }

    private String hashSenha(String senha) {
        return Integer.toString(senha.hashCode());
    }
}
