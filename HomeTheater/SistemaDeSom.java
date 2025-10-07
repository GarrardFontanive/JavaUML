package HomeTheater;

public class SistemaDeSom extends EquipamentoEletronico {
    private String marca;
    private String modelo;
    private float potencia;

    public SistemaDeSom(String marca, String modelo, float potencia, float tensao, float consumo) {
        super(tensao, consumo);
        this.marca = marca;
        this.modelo = modelo;
        this.potencia = potencia;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public float getPotencia() {
        return potencia;
    }

    public void setPotencia(float potencia) {
        this.potencia = potencia;
    }

    @Override
    public String toString() {
        return "Marca: " + marca + ", Modelo: " + modelo + ", Potência: " + potencia + "W, " + super.toString();
    }
}