package ContaAvancada;

public class Main {
    public static void main(String[] args) {
        Banco meuBanco = new Banco(104, "Caixa Econômica", 5000);
        Pessoa cliente1 = new Pessoa("Carlos", "Lages, SC");
        Pessoa cliente2 = new Pessoa("Curvello", "Rio do Sul, SC");
        CartaoDeCredito cartaoCliente2 = new CartaoDeCredito(12345, "Visa", 5000.0, "Platinum");

        ContaSimples contaCarlos = new ContaSimples(meuBanco, 123, 1001, cliente1);
        ContaEspecial contaCurvello = new ContaEspecial(meuBanco, 456, 2002, cliente2, 1000.0, cartaoCliente2);

        System.out.println("--- ESTADO INICIAL ---");
        System.out.println(contaCarlos);
        System.out.println(contaCurvello);

        System.out.println("\n--- REALIZANDO OPERAÇÕES ---");
        contaCarlos.deposito(500.0);
        contaCarlos.depositoPoupanca(1000.0);
        System.out.println("Saque de R$ 200 da Conta Simples: " + (contaCarlos.saque(200.0) ? "SUCESSO" : "FALHA"));
        System.out.println("Saque de R$ 400 da Conta Simples: " + (contaCarlos.saque(400.0) ? "SUCESSO" : "FALHA"));

        contaCurvello.deposito(500.0);
        System.out.println("Saque de R$ 800 da Conta Especial: " + (contaCurvello.saque(800.0) ? "SUCESSO" : "FALHA"));

        System.out.println("\n--- ESTADO FINAL ---");
        System.out.println(contaCarlos);
        System.out.println(contaCurvello);
    }
}