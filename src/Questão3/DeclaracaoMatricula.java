package Questão3;

public class DeclaracaoMatricula extends GeradorDocumento {
    @Override
    protected void gerarCorpo() {
        System.out.println("Corpo: Declaramos que o aluno está devidamente matriculado.");
    }
}

class HistoricoEscolar extends GeradorDocumento {
    @Override
    protected void gerarCorpo() {
        System.out.println("Corpo: Segue a lista de disciplinas e notas do aluno.");
    }
}