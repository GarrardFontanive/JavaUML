package ContaAvancada;

public class ContaSimples extends ContaBancaria {
    private double saldoPoupanca;

    public ContaSimples(Banco banco, int agencia, int numeroDaConta, Pessoa correntista) {
        super(banco, agencia, numeroDaConta, correntista);
        this.saldoPoupanca = 0.0;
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
        if (valor > 0 && getSaldo() >= valor) {
            setSaldo(getSaldo() - valor);
            return true;
        }
        return false;
    }

    public boolean depositoPoupanca(double valor) {
        if (valor > 0) {
            this.saldoPoupanca += valor;
            return true;
        }
        return false;
    }

    public boolean saquePoupanca(double valor) {
        if (valor > 0 && this.saldoPoupanca >= valor) {
            this.saldoPoupanca -= valor;
            return true;
        }
        return false;
    }

    public double getSaldoPoupanca() {
        return saldoPoupanca;
    }

    @Override
    public String toString() {
        return "[CONTA SIMPLES] " + super.toString() +
                String.format(", Saldo Poupança: R$ %.2f", saldoPoupanca);
    }
}