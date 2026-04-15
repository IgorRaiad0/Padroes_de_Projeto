package Questão04;

public class ReproduzindoState implements EstadoPlayer {
    @Override
    public void clicarPlay(VideoPlayer player) { /* Nada acontece */ }

    @Override
    public void clicarPause(VideoPlayer player) {
        System.out.println("Pausando vídeo.");
        player.setEstado(new PausadoState());
    }

    @Override
    public void clicarStop(VideoPlayer player) {
        System.out.println("Vídeo encerrado.");
        player.setEstado(new ParadoState());
    }

}
