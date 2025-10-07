package ContaAvancada;

public class Banco {
    private int codigo;
    private String nome;
    private int numeroAgencias;

    public Banco(int codigo, String nome, int numeroAgencias) {
        this.codigo = codigo;
        this.nome = nome;
        this.numeroAgencias = numeroAgencias;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public int getNumeroAgencias() {
        return numeroAgencias;
    }

    @Override
    public String toString() {
        return "Banco{nome='" + nome + "'}";
    }
}