package Questão3;

public abstract class GeradorDocumento {

    // Método Template (final para não ser alterado) [8, 9]
    public final void emitirDocumento(String aluno) {
        buscarDados(aluno);
        montarCabecalho();
        gerarCorpo(); // Passo variável
        assinarDigitalmente();
        download();
    }

    private void buscarDados(String aluno) { System.out.println("Buscando dados de " + aluno); }
    private void montarCabecalho() { System.out.println("Cabeçalho Institucional IFMA"); }
    private void assinarDigitalmente() { System.out.println("Documento Assinado."); }
    private void download() { System.out.println("Link de download gerado."); }

    // Passo que as subclasses devem implementar [6]
    protected abstract void gerarCorpo();
}