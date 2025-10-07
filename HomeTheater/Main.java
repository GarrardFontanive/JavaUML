package HomeTheater;

public class Main {
    public static void main(String[] args) {

        SistemaDeVideo meuVideo = new SistemaDeVideo("LG", "OLED C3", "TV", "4K", 110f, 150f);
        SistemaDeSom meuSom = new SistemaDeSom("Yamaha", "YHT-1840", 500f, 110f, 250f);

        HomeTheater minhaSala = new HomeTheater(meuSom, meuVideo);

        System.out.println("=========================================");
        System.out.println(minhaSala.toString());
        System.out.println("=========================================");
    }
}