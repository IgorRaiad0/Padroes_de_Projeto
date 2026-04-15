package Questão01;

public class Pdf implements Exportador{
    @Override
    public void exportar(String conteudo) {
        System.out.println("Exportando para PDF: " + conteudo);
    }
}
