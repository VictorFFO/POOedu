package repository;

import model.Professor;
import java.util.ArrayList;
import java.util.List;

public class ProfessorRepository {

    private List<Professor> professores = new ArrayList<>();
    private int proximoId = 2001;

    public void salvar(Professor professor) {
        if (professor.getRegistro() == 0) {
            professor.setRegistro(proximoId++);
        }
        professores.add(professor);
    }

    public List<Professor> listarTodos() {
        return new ArrayList<>(professores);
    }

    public Professor buscarPorRegistro(int registro) {
        for (Professor prof : professores) {
            if (prof.getRegistro() == registro) {
                return prof;
            }
        }
        return null;
    }
}
