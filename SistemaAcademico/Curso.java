package SistemaAcademico;

import java.util.ArrayList;
import java.util.List;

public class Curso {
    private int id;
    private String nome;
    private List<Fase> fases;

    public Curso(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.fases = new ArrayList<>(); // A lista começa vazia
    }

    public void adicionarFase(Fase fase) {
        this.fases.add(fase);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public List<Fase> getFases() {
        return fases;
    }
}