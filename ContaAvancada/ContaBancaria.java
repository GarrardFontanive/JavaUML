package ContaAvancada;

public abstract class ContaBancaria {
    private Banco banco;
    private int agencia;
    private int numeroDaConta;
    private double saldo;
    private Pessoa correntista;

    public ContaBancaria(Banco banco, int agencia, int numeroDaConta, Pessoa correntista) {
        this.banco = banco;
        this.agencia = agencia;
        this.numeroDaConta = numeroDaConta;
        this.correntista = correntista;
        this.saldo = 0.0;
    }

    public abstract boolean deposito(double valor);

    public abstract boolean saque(double valor);

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Banco getBanco() {
        return banco;
    }

    public int getAgencia() {
        return agencia;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public Pessoa getCorrentista() {
        return correntista;
    }

    @Override
    public String toString() {
        return String.format("Correntista: %s, Ag: %d, CC: %d, Saldo: R$ %.2f",
                correntista.getNome(), agencia, numeroDaConta, saldo);
    }
}