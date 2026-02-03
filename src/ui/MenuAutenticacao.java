package ui;

import model.Usuario;
import service.AutenticacaoService;

import java.util.Scanner;

public class MenuAutenticacao {

    private Scanner scanner;
    private AutenticacaoService autenticacaoService;
    private Usuario usuarioLogado;

    public MenuAutenticacao(Scanner scanner, AutenticacaoService autenticacaoService) {
        this.scanner = scanner;
        this.autenticacaoService = autenticacaoService;
        this.usuarioLogado = null;
    }

    public Usuario exibirLogin() {

        System.out.println("      LOGIN - EDUCONNECT    ");

        while (usuarioLogado == null) {
            System.out.print("\nLogin: ");
            String login = scanner.nextLine();
            System.out.print("Senha: ");
            String senha = scanner.nextLine();

            usuarioLogado = autenticacaoService.autenticar(login, senha);

            if (usuarioLogado != null) {
                String tipo = autenticacaoService.getTipoUsuario(usuarioLogado);
                System.out.println("\nBem-vindo, " + usuarioLogado.getNome() + " (" + tipo + ")!");
                return usuarioLogado;
            }
        }
        return null;
    }
}
