package ContaAvancada;

public class CartaoDeCredito {
    private int numero;
    private String operadora;
    private double limite;
    private String tipoDeCartao;

    public CartaoDeCredito(int numero, String operadora, double limite, String tipoDeCartao) {
        this.numero = numero;
        this.operadora = operadora;
        this.limite = limite;
        this.tipoDeCartao = tipoDeCartao;
    }

    public int getNumero() {
        return numero;
    }

    public String getOperadora() {
        return operadora;
    }

    public double getLimite() {
        return limite;
    }

    public String getTipoDeCartao() {
        return tipoDeCartao;
    }

    @Override
    public String toString() {
        return "CartaoDeCredito{numero=" + numero + ", tipo='" + tipoDeCartao + "'}";
    }
}
