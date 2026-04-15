package Questão04;

public class ParadoState implements EstadoPlayer {
    public void clicarPlay(VideoPlayer player) {
        System.out.println("Iniciando vídeo do começo.");
        player.setEstado(new ReproduzindoState());
    }
    public void clicarPause(VideoPlayer player) { /* Nada acontece */ }
    public void clicarStop(VideoPlayer player) { /* Já está parado */ }
}