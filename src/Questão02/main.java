package Questão02;

public class main {
    public static void main(String[] args) {
        CarrinhoCompra carrinho = new CarrinhoCompra(100.0);

        carrinho.setPromocao(new DescontoPercentual());
        carrinho.finalizarCompra(); // Valor final: R$ 90.0

        carrinho.setPromocao(new FreteGratis());
        carrinho.finalizarCompra(); // Frete de R$ 20,00 zerado. Valor final: R$ 100.0
    }

    //strategy
}
