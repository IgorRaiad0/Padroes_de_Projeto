package Questão01;

public class main {

    public static void main(String[] args) {
        GerarRelatorio gerador = new GerarRelatorio();

        gerador.gerar("dados");

        gerador.setExportador(new Pdf());
        gerador.gerar("dados");

        gerador.setExportador(new Xml());
        gerador.gerar("dados");

        gerador.setExportador(new Csv());
        gerador.gerar("dados");
    }

    //strategy
}
