package Computador;

public class PlacaMae {
    private String marca;
    private String modelo;
    private Processador processador;
    private HD hd;
    private Memoria memoria;

    public PlacaMae(String marca, String modelo, Processador processador, HD hd, Memoria memoria) {
        this.marca = marca;
        this.modelo = modelo;
        this.processador = processador;
        this.hd = hd;
        this.memoria = memoria;
    }

    @Override
    public String toString() {
        return "Placa Mãe: " + marca + " " + modelo + "\n" +
                "    - " + processador.toString() + "\n" +
                "    - " + memoria.toString() + "\n" +
                "    - " + hd.toString();
    }
}