package Questão01;

public class Csv implements Exportador{
    @Override
    public void exportar(String conteudo) {
        System.out.println("Exportando para CSV: " + conteudo);
    }
}
