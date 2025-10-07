package SistemaAcademico;

import java.util.ArrayList;
import java.util.List;

public class Fase {
    private int id;
    private int numero;
    private List<Disciplina> disciplinas;

    public Fase(int id, int numero) {
        this.id = id;
        this.numero = numero;
        this.disciplinas = new ArrayList<>();
    }

    public void adicionarDisciplina(Disciplina disciplina) {
        this.disciplinas.add(disciplina);
    }

    public int getId() {
        return id;
    }

    public int getNumero() {
        return numero;
    }

    public List<Disciplina> getDisciplinas() {
        return disciplinas;
    }
}