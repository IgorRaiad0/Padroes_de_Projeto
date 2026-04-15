package Questão04;

public class VideoPlayer {
    private EstadoPlayer estadoAtual;

    public VideoPlayer() {
        this.estadoAtual = new ParadoState(); // Estado inicial [16]
    }

    public void setEstado(EstadoPlayer estado) { this.estadoAtual = estado; }

    public void play() { estadoAtual.clicarPlay(this); }
    public void pause() { estadoAtual.clicarPause(this); }
    public void stop() { estadoAtual.clicarStop(this); }
}

