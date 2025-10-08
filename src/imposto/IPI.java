package imposto;

public class IPI implements Imposto {
    private double frete;
    private double seguro;

    public IPI(double frete, double seguro) {
        this.frete = frete;
        this.seguro = seguro;
    }

    @Override
    public double calcular(double valorProduto) {
        double baseCalculo = valorProduto + frete + seguro;
        return baseCalculo * 0.0015; // 0,15%
    }
}
