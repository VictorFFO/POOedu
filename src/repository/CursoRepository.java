package repository;

import model.Curso;
import java.util.ArrayList;
import java.util.List;

public class CursoRepository {

    private List<Curso> cursos = new ArrayList<>();
    private int proximoCodigo = 101;

    public void salvar(Curso curso) {
        if (curso.getCodigo() == 0) {
            curso.setCodigo(proximoCodigo++);
        }
        cursos.add(curso);
    }

    public List<Curso> listarTodos() {
        return new ArrayList<>(cursos);
    }

    public Curso buscarPorCodigo(int codigo) {
        for (Curso curso : cursos) {
            if (curso.getCodigo() == codigo) {
                return curso;
            }
        }
        return null;
    }
}
