package Questão04;

public class PausadoState implements EstadoPlayer {
    public void clicarPlay(VideoPlayer player) {
        System.out.println("Retomando vídeo do ponto onde parou.");
        player.setEstado(new ReproduzindoState());
    }
    public void clicarPause(VideoPlayer player) { /* Nada acontece */ }
    public void clicarStop(VideoPlayer player) {
        System.out.println("Vídeo encerrado.");
        player.setEstado(new ParadoState());
    }
}