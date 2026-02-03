package repository;

import model.Turma;
import java.util.ArrayList;
import java.util.List;

public class TurmaRepository {

    private List<Turma> turmas = new ArrayList<>();
    private int proximoCodigo = 1;

    public void salvar(Turma turma) {
        if (turma.getCodigo() == null || turma.getCodigo().isEmpty()) {
            turma.setCodigo("TURMA" + proximoCodigo++);
        }
        turmas.add(turma);
    }

    public List<Turma> listarTodos() {
        return new ArrayList<>(turmas);
    }

    public Turma buscarPorCodigo(String codigo) {
        for (Turma turma : turmas) {
            if (turma.getCodigo().equals(codigo)) {
                return turma;
            }
        }
        return null;
    }
}
