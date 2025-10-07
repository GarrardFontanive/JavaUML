package Computador;

public class Monitor {
    private String marca;
    private String tipo;
    private String resolucao;

    public Monitor(String marca, String tipo, String resolucao) {
        this.marca = marca;
        this.tipo = tipo;
        this.resolucao = resolucao;
    }

    @Override
    public String toString() {
        return "Monitor: " + marca + " " + tipo + " " + resolucao;
    }
}