package Computador;

public class EquipamentoEletronico {
    private float tensao;
    private float consumo;

    public EquipamentoEletronico(float tensao, float consumo) {
        this.tensao = tensao;
        this.consumo = consumo;
    }

    public float getTensao() {
        return tensao;
    }

    public float getConsumo() {
        return consumo;
    }

    @Override
    public String toString() {
        return "Tensão: " + tensao + "V, Consumo Total: " + consumo + "W";
    }
}