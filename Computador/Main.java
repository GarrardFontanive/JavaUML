package Computador;

public class Main {
    public static void main(String[] args) {
        Processador m1CPU = new Processador("Apple", "M1", 3.2f, 12f);
        Memoria m1Memoria = new Memoria("Apple", "Memória Unificada", 8f, 4266f);
        HD m1SSD = new HD("Apple", "SSD Integrado", 256f, 0);

        PlacaMae placaLogica = new PlacaMae("Apple", "Placa Lógica M1", m1CPU, m1SSD, m1Memoria);

        Gabinete unibody = new Gabinete("MacBook Air Unibody", "Laptop", 0, placaLogica);

        Monitor retina = new Monitor("Apple", "Retina Integrada", "2560x1600");
        Teclado magicKeyboard = new Teclado("Apple", "Magic Keyboard Integrado");
        Mouse trackpad = new Mouse("Apple", "Trackpad Force Touch");

        Computador macM1 = new Computador("Apple", "MacBook Air (M1, 2020)", unibody, magicKeyboard, trackpad, retina, 110f, 45f);

        System.out.println(macM1.toString());
    }
}