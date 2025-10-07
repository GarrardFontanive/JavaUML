package SistemaAcademico;

public class Avaliacao {
    private String descricao;
    private double nota;
    private Professor professor; // Guarda quem registrou a avaliação

    public Avaliacao(String descricao, double nota, Professor professor) {
        this.descricao = descricao;
        this.nota = nota;
        this.professor = professor;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getNota() {
        return nota;
    }

    public Professor getProfessor() {
        return professor;
    }
}