package Questão02;

public class DescontoPercentual implements PromocaoStrategy {
    @Override
    public double calcularDesconto(double valorTotal) {
        return valorTotal * 0.10; // 10% de desconto
    }


    }


