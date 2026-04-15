package Questão02;

public class Cashback implements PromocaoStrategy {
    @Override
    public double calcularDesconto(double valorTotal) {
        System.out.println("R$ " + (valorTotal * 0.05) + " creditado na conta do cliente.");
        return 0;
    }
}
