package SistemaAcademico;

import java.util.Date;

public class Frequencia {
    private Date data;
    private boolean presente;
    private Professor professor; // Guarda quem registrou a frequência

    public Frequencia(Date data, boolean presente, Professor professor) {
        this.data = data;
        this.presente = presente;
        this.professor = professor;
    }

    public Date getData() {
        return data;
    }

    public boolean isPresente() {
        return presente;
    }

    public Professor getProfessor() {
        return professor;
    }
}