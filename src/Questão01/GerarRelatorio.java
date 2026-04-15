package Questão01;

public class GerarRelatorio {
    private Exportador exportador;

    public void setExportador(Exportador exportador) {
        this.exportador = exportador;
    }

    public void gerar(String dados){
        if (exportador != null) {
            exportador.exportar(dados);
        } else System.out.println("Nenhum exportador definido");

    }
}
