package Questão3;

public class CertificadoConclusao extends GeradorDocumento {
    @Override
    protected void gerarCorpo() {
        System.out.println("Corpo: O aluno concluiu o curso com sucesso.");
    }

}
