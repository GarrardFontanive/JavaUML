package Computador;

public class HD {
    private String marca;
    private String modelo;
    private float capacidade;
    private int rpm;

    public HD(String marca, String modelo, float capacidade, int rpm) {
        this.marca = marca;
        this.modelo = modelo;
        this.capacidade = capacidade;
        this.rpm = rpm;
    }

    @Override
    public String toString() {
        return "HD: " + capacidade + "GB " + marca + " " + modelo + " " + rpm + " RPM";
    }
}