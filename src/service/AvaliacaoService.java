package service;

import model.Aluno;
import model.Avaliacao;
import model.Turma;
import repository.AlunoRepository;
import repository.AvaliacaoRepository;
import repository.TurmaRepository;

import java.util.List;

public class AvaliacaoService {

    private AvaliacaoRepository avaliacaoRepository;
    private TurmaRepository turmaRepository;
    private AlunoRepository alunoRepository;

    public AvaliacaoService(AvaliacaoRepository avRepo, TurmaRepository turmaRepo, AlunoRepository alunoRepo) {
        this.avaliacaoRepository = avRepo;
        this.turmaRepository = turmaRepo;
        this.alunoRepository = alunoRepo;
    }

    public void registrarAvaliacao(String codigoTurma, int matriculaAluno, String descricao, double nota) {
        Turma turma = turmaRepository.buscarPorCodigo(codigoTurma);
        Aluno aluno = alunoRepository.buscarPorMatricula(matriculaAluno);

        if (turma == null || aluno == null) {
            throw new IllegalArgumentException("Turma ou aluno não encontrado!");
        }

        if (!turma.getAlunos().contains(aluno)) {
            throw new IllegalArgumentException("Aluno não está matriculado nesta turma!");
        }

        Avaliacao avaliacao = new Avaliacao(descricao, aluno);
        avaliacao.atribuirNota(nota);
        avaliacaoRepository.salvar(avaliacao);
    }

    public void consultarNotasAluno(int matriculaAluno) {
        List<Avaliacao> avaliacoes = avaliacaoRepository.buscarPorAluno(matriculaAluno);
        Aluno aluno = alunoRepository.buscarPorMatricula(matriculaAluno);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }

        System.out.println("\n=== NOTAS DO ALUNO: " + aluno.getNome() + " ===");

        if (avaliacoes.isEmpty()) {
            System.out.println("Nenhuma avaliação registrada.");
            return;
        }

        double soma = 0;
        for (Avaliacao av : avaliacoes) {
            System.out.println("- " + av.getDescricao() + ": " + av.getNota());
            soma += av.getNota();
        }

        double media = soma / avaliacoes.size();
        System.out.println("\nMédia: " + String.format("%.2f", media));
    }

    public void listarTodasAvaliacoes() {
        List<Avaliacao> avaliacoes = avaliacaoRepository.listarTodas();

        if (avaliacoes.isEmpty()) {
            System.out.println("Nenhuma avaliação registrada.");
            return;
        }

        System.out.println("=== TODAS AS AVALIAÇÕES ===");
        for (Avaliacao av : avaliacoes) {
            System.out.println("ID: " + av.getId() +
                    " | Aluno: " + av.getAluno().getNome() +
                    " | Avaliação: " + av.getDescricao() +
                    " | Nota: " + (av.notaAtribuida() ? av.getNota() : "N/A"));
        }
    }
}
