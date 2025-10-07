package PessoaMotorCarro;

public class Main {
    public static void main(String[] args) {
        Pessoa donoDoCarro = new Pessoa("Carlos", "Rua das Flores, 123");
        Motor motorDoCarro = new Motor("AP", 2.0f, 4, "Flex");

        Carro meuCarro = new Carro("Volkswagen", "Gol GTI", "Azul", 1994, donoDoCarro, motorDoCarro);

        System.out.println(meuCarro.toString());
    }
}