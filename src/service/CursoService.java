package service;

import model.Curso;
import model.CursoEAD;
import model.CursoPresencial;
import repository.CursoRepository;
import java.util.List;

public class CursoService {

    private CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public Curso cadastrarCurso(String nome, int cargaHoraria, String tipo, String informacao) {
        Curso curso = null;

        if (tipo.equalsIgnoreCase("presencial")) {
            // 👇 Aqui deve passar "informacaoLocal" como sala
            curso = new CursoPresencial(nome, 0, cargaHoraria, informacao);
        } else if (tipo.equalsIgnoreCase("ead")) {
            // 👇 Aqui deve passar "informacaoLocal" como plataforma
            curso = new CursoEAD(nome, 0, cargaHoraria, informacao);
        }
        cursoRepository.salvar(curso);
        return curso;
    }

    public void listarCursosComTipo() {
        List<Curso> cursos = cursoRepository.listarTodos();

        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
            return;
        }

        System.out.println("\n=== CURSOS CADASTRADOS ===");
        for (Curso curso : cursos) {
            System.out.println("Código: " + curso.getCodigo());
            System.out.println("Nome: " + curso.getNomeCurso());
            System.out.println("Carga Horária: " + curso.getCargaHoraria() + "h");

            // Detecta tipo e mostra informações específicas
            if (curso instanceof CursoPresencial) {
                CursoPresencial presencial = (CursoPresencial) curso;
                System.out.println("Tipo: Presencial");
                System.out.println("Sala: " + presencial.getSala());
            } else if (curso instanceof CursoEAD) {
                CursoEAD ead = (CursoEAD) curso;
                System.out.println("Tipo: EAD");
                System.out.println("Plataforma: " + ead.getPlataforma());
            } else {
                System.out.println("Tipo: Não especificado");
            }

            System.out.println("-------------------");
        }
    }
}
