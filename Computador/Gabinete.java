package Computador;

public class Gabinete {
    private String modelo;
    private String tipo;
    private int baias;
    private PlacaMae placaMae;

    public Gabinete(String modelo, String tipo, int baias, PlacaMae placaMae) {
        this.modelo = modelo;
        this.tipo = tipo;
        this.baias = baias;
        this.placaMae = placaMae;
    }

    @Override
    public String toString() {
        return "Gabinete: " + modelo + " " + tipo + "\n" +
                "  - " + placaMae.toString();
    }
}