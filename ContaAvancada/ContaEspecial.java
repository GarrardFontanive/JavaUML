package ContaAvancada;

public class ContaEspecial extends ContaBancaria {
    private int diasSemJuros;
    private double limite;
    private CartaoDeCredito cartao;

    public ContaEspecial(Banco banco, int agencia, int numeroDaConta, Pessoa correntista, double limite, CartaoDeCredito cartao) {
        super(banco, agencia, numeroDaConta, correntista);
        this.limite = limite;
        this.cartao = cartao;
        this.diasSemJuros = 10;
    }

    @Override
    public boolean deposito(double valor) {
        if (valor > 0) {
            setSaldo(getSaldo() + valor);
            return true;
        }
        return false;
    }

    @Override
    public boolean saque(double valor) {
        if (valor > 0 && (getSaldo() + this.limite) >= valor) {
            setSaldo(getSaldo() - valor);
            return true;
        }
        return false;
    }

    public double getLimite() {
        return limite;
    }

    public CartaoDeCredito getCartao() {
        return cartao;
    }

    @Override
    public String toString() {
        return "[CONTA ESPECIAL] " + super.toString() +
                String.format(", Limite: R$ %.2f", limite);
    }
}