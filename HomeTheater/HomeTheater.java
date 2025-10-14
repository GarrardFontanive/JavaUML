package HomeTheater;

public class HomeTheater {
    protected SistemaDeSom som;
    protected SistemaDeVideo video;
    public HomeTheater(SistemaDeSom som, SistemaDeVideo video) {
        this.som = som;
        this.video = video;
    }

    public SistemaDeSom getSom() {
        return som;
    }

    public void setSom(SistemaDeSom som) {
        this.som = som;
    }

    public SistemaDeVideo getVideo() {
        return video;
    }

    public void setVideo(SistemaDeVideo video) {
        this.video = video;
    }

    @Override
    public String toString() {
        return "Home Theater Composto por:\n" +
                "  - Sistema de Vídeo: " + video.toString() + "\n" +
                "  - Sistema de Som:   " + som.toString();
    }
}
