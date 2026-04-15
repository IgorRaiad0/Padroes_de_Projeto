package Questão02;

public class CarrinhoCompra {
    private double valorTotal;
    private PromocaoStrategy promocao;

    public CarrinhoCompra(double valorTotal) {
        this.valorTotal = valorTotal;
    }
    // Permite trocar o comportamento em tempo de execução
    public void setPromocao(PromocaoStrategy promocao) {
        this.promocao = promocao;
    }

    public void finalizarCompra() {
        double desconto = promocao.calcularDesconto(valorTotal);
        System.out.println("Valor final: R$ " + (valorTotal - desconto));
    }
}
