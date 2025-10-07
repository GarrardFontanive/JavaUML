package HomeTheater;

public class SistemaDeVideo extends EquipamentoEletronico {
    private String marca;
    private String modelo;
    private String tipo;
    private String resolucao;

    public SistemaDeVideo(String marca, String modelo, String tipo, String resolucao, float tensao, float consumo) {
        super(tensao, consumo);
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.resolucao = resolucao;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getResolucao() {
        return resolucao;
    }

    public void setResolucao(String resolucao) {
        this.resolucao = resolucao;
    }

    @Override
    public String toString() {
        return "Marca: " + marca + ", Modelo: " + modelo + ", Tipo: " + tipo + ", Resolução: " + resolucao + ", " + super.toString();
    }
}