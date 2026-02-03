package repository;

import model.Aluno;
import java.util.ArrayList;
import java.util.List;

public class AlunoRepository {

    private List<Aluno> alunos = new ArrayList<>();
    private int proximoId = 1001;

    public void salvar(Aluno aluno) {
        if (aluno.getMatricula() == 0) {
            aluno.setMatricula(proximoId++);
        }
        alunos.add(aluno);
    }

    public List<Aluno> listarTodos() {
        return new ArrayList<>(alunos);
    }

    public Aluno buscarPorMatricula(int matricula) {
        for (Aluno aluno : alunos) {
            if (aluno.getMatricula() == matricula) {
                return aluno;
            }
        }
        return null;
    }
}
