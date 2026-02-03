package ui;

import service.*;

import java.util.Scanner;

public class MenuPrincipal {

    private Scanner scanner;
    private MenuCadastros menuCadastros;
    private MenuTurmas menuTurmas;
    private MenuAvaliacoes menuAvaliacoes;
    private MenuRelatorios menuRelatorios;
    private MenuAutenticacao menuAutenticacao;

    public MenuPrincipal(AlunoService alunoService, ProfessorService professorService, CursoService cursoService, TurmaService turmaService, AvaliacaoService avaliacaoService, RelatorioService relatorioService, AutenticacaoService autenticacaoService) {
        this.scanner = new Scanner(System.in);
        this.menuCadastros = new MenuCadastros(scanner, alunoService, professorService, cursoService);
        this.menuTurmas = new MenuTurmas(scanner, turmaService);
        this.menuAvaliacoes = new MenuAvaliacoes(scanner, avaliacaoService);
        this.menuRelatorios = new MenuRelatorios(scanner, relatorioService);
        this.menuAutenticacao = new MenuAutenticacao(scanner, autenticacaoService);
    }

    public void exibir() {
        int opcao;

        menuAutenticacao.exibirLogin();


        do {
            System.out.println("     SISTEMA EDUCONNECT       ");

            System.out.println(" 1. Cadastros                 ");
            System.out.println(" 2. Gerenciar Turmas          ");
            System.out.println(" 3. Registrar Avaliações      ");
            System.out.println(" 4. Relatórios                ");
            System.out.println(" 0. Sair                      ");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1 -> menuCadastros.exibir();
                case 2 -> menuTurmas.exibir();
                case 3 -> menuAvaliacoes.exibir();
                case 4 -> menuRelatorios.exibir();
                case 0 -> System.out.println("Saindo do sistema...");
                default -> System.out.println("Opção inválida!");
            }

        } while(opcao != 0);

        scanner.close();
    }
}
