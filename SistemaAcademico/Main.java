package SistemaAcademico;

import java.util.Date;

public class Main {

    public static void main(String[] args) {
        Curso curso = new Curso(21, "Ciência da Computação");
        Matricula matricula = configurarCenario(curso);
        exibirRelatorio(matricula, curso);
    }

    public static Matricula configurarCenario(Curso curso) {
        Professor curvello = new Professor(1, "Prof. Curvêllo");
        Aluno carlos = new Aluno(101, "Carlos");

        Fase segundaFase = new Fase(2, 2);
        Disciplina poo = new Disciplina(202, "Programação Orientada a Objeto");

        poo.adicionarProfessor(curvello);
        segundaFase.adicionarDisciplina(poo);
        curso.adicionarFase(segundaFase);

        Matricula matricula = new Matricula(carlos, poo);

        matricula.adicionarAvaliacao(new Avaliacao("Avaliação UML para Java", 9.5, curvello));
        matricula.adicionarAvaliacao(new Avaliacao("Prova Final", 7.5, curvello));

        matricula.adicionarFrequencia(new Frequencia(new Date(), true, curvello));
        matricula.adicionarFrequencia(new Frequencia(new Date(), true, curvello));
        matricula.adicionarFrequencia(new Frequencia(new Date(), true, curvello));
        matricula.adicionarFrequencia(new Frequencia(new Date(), true, curvello));

        return matricula;
    }

    public static void exibirRelatorio(Matricula matricula, Curso curso) {
        double somaNotas = 0;
        for (Avaliacao avaliacao : matricula.getAvaliacoes()) {
            somaNotas += avaliacao.getNota();
        }
        double mediaFinal = somaNotas / matricula.getAvaliacoes().size();

        int totalAulas = matricula.getFrequencias().size();
        int presencas = 0;
        for (Frequencia frequencia : matricula.getFrequencias()) {
            if (frequencia.isPresente()) {
                presencas++;
            }
        }
        double percentualFrequencia = (totalAulas > 0) ? ((double) presencas / totalAulas) * 100 : 100;

        if (mediaFinal >= 7.0 && percentualFrequencia >= 75.0) {
            matricula.setSituacao("Aprovado");
        } else if (percentualFrequencia < 75.0) {
            matricula.setSituacao("Reprovado por Falta");
        } else {
            matricula.setSituacao("Reprovado por Nota");
        }

        System.out.println("=========================================");
        System.out.println("Aluno: " + matricula.getAluno().getNome());
        System.out.println("Curso: " + curso.getNome());
        System.out.println("Disciplina: " + matricula.getDisciplina().getNome());
        System.out.println("-----------------------------------------");
        System.out.printf("Média Final: %.2f\n", mediaFinal);
        System.out.printf("Frequência: %.0f%%\n", percentualFrequencia);
        System.out.println("-----------------------------------------");
        System.out.println("Situação Final: " + matricula.getSituacao());
        System.out.println("=========================================");
    }
}