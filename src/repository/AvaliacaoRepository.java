package repository;

import model.Avaliacao;

import java.util.ArrayList;
import java.util.List;

public class AvaliacaoRepository {

    private List<Avaliacao> avaliacoes = new ArrayList<>();
    private int proximoId = 1;

    public void salvar(Avaliacao avaliacao) {
        avaliacao.setId(proximoId++);
        avaliacoes.add(avaliacao);
    }

    public List<Avaliacao> listarTodas() {
        return new ArrayList<>(avaliacoes);
    }

    public List<Avaliacao> buscarPorAluno(int matriculaAluno) {
        List<Avaliacao> resultado = new ArrayList<>();
        for (Avaliacao avaliacao : avaliacoes) {
            if (avaliacao.getAluno().getMatricula() == matriculaAluno) {
                resultado.add(avaliacao);
            }
        }
        return resultado;
    }
}
