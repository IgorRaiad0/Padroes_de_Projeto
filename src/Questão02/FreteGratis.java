package Questão02;

public class FreteGratis implements PromocaoStrategy {
    @Override
    public double calcularDesconto(double valorTotal) {
        System.out.println("Frete de R$ 20,00 zerado.");
        return 0;
    }
}