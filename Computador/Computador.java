package Computador;

public class Computador extends EquipamentoEletronico {
    private String marca;
    private String modelo;
    private Gabinete gabinete;
    private Teclado teclado;
    private Mouse mouse;
    private Monitor monitor;

    public Computador(String marca, String modelo, Gabinete gabinete, Teclado teclado, Mouse mouse, Monitor monitor, float tensao, float consumo) {
        super(tensao, consumo);
        this.marca = marca;
        this.modelo = modelo;
        this.gabinete = gabinete;
        this.teclado = teclado;
        this.mouse = mouse;
        this.monitor = monitor;
    }

    @Override
    public String toString() {
        return "Computador " + marca + " " + modelo + "\n" +
                "----------------------------------------\n" +
                "COMPONENTES INTERNOS:\n" +
                gabinete.toString() + "\n\n" +
                "PERIFÉRICOS:\n" +
                "  - " + monitor.toString() + "\n" +
                "  - " + teclado.toString() + "\n" +
                "  - " + mouse.toString() + "\n\n" +
                "DADOS ELÉTRICOS:\n" +
                "  - " + super.toString();
    }
}
