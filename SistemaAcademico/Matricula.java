package SistemaAcademico;

import java.util.ArrayList;
import java.util.List;

public class Matricula {
    private Aluno aluno;
    private Disciplina disciplina;
    private String situacao;
    private List<Frequencia> frequencias;
    private List<Avaliacao> avaliacoes;

    public Matricula(Aluno aluno, Disciplina disciplina) {
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.situacao = "Cursando"; // Uma matrícula sempre começa como "Cursando"
        this.frequencias = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
    }

    public void adicionarFrequencia(Frequencia frequencia) {
        this.frequencias.add(frequencia);
    }

    public void adicionarAvaliacao(Avaliacao avaliacao) {
        this.avaliacoes.add(avaliacao);
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public List<Frequencia> getFrequencias() {
        return frequencias;
    }

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }
}