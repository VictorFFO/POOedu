import repository.*;
import service.*;
import ui.MenuPrincipal;

void main() {

    System.out.println("Iniciando Sistema...\n");

    // 1. Inicializa repositórios
    AlunoRepository alunoRepo = new AlunoRepository();
    ProfessorRepository professorRepo = new ProfessorRepository();
    CursoRepository cursoRepo = new CursoRepository();
    TurmaRepository turmaRepo = new TurmaRepository();
    AvaliacaoRepository avaliacaoRepo = new AvaliacaoRepository();

    // 2. Inicializa serviços
    AlunoService alunoService = new AlunoService(alunoRepo, cursoRepo);
    ProfessorService professorService = new ProfessorService(professorRepo, cursoRepo);
    CursoService cursoService = new CursoService(cursoRepo);
    TurmaService turmaService = new TurmaService(turmaRepo, professorRepo, cursoRepo, alunoRepo);
    AvaliacaoService avaliacaoService = new AvaliacaoService(avaliacaoRepo, turmaRepo, alunoRepo);
    RelatorioService relatorioService = new RelatorioService(alunoRepo, professorRepo, cursoRepo, turmaRepo);
    AutenticacaoService autenticacaoService = new AutenticacaoService(alunoRepo, professorRepo);

    // 3. Cria alguns dados iniciais para teste
    inicializarDadosTeste(cursoService, professorService, alunoService);

    // 4. Inicia o sistema
    MenuPrincipal menu = new MenuPrincipal(alunoService, professorService, cursoService, turmaService, avaliacaoService, relatorioService, autenticacaoService);
    menu.exibir();

    System.out.println("\nSistema finalizado.");
}

private static void inicializarDadosTeste(CursoService cursoService, ProfessorService professorService, AlunoService alunoService) {
    // Cria alguns cursos
    cursoService.cadastrarCurso("Java Orientado a Objetos", 60, "presencial", "Sala 13");
    cursoService.cadastrarCurso("Banco de Dados", 40, "ead", "Studeo");

    // Cria alguns professores
    professorService.cadastrarProfessor("Dr. Silva", "silva", "123", "Programação", 101);
    professorService.cadastrarProfessor("Dra. Santos", "santos", "456", "Banco de Dados", 102);

    // Cria alguns alunos
    alunoService.cadastrarAluno("João", "joao", "123", 101);
    alunoService.cadastrarAluno("Maria", "maria", "456", 101);

    System.out.println("Dados de teste criados!");
}



