package Questão3;

public class main {
    public static void main(String[] args) {
        GeradorDocumento doc1 = new DeclaracaoMatricula();
        GeradorDocumento doc2 = new HistoricoEscolar();
        GeradorDocumento doc3 = new CertificadoConclusao();

        doc1.emitirDocumento("Igor Ryan");
        System.out.println();
        doc2.emitirDocumento("Igor Ryan");
        System.out.println();
        doc3.emitirDocumento("João da Silva");
    }

    //template metodo
}
