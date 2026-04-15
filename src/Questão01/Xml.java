package Questão01;

public class Xml implements Exportador{
    @Override
    public void exportar(String conteudo) {
        System.out.println("Exportando para XML: " + conteudo);
    }
}
