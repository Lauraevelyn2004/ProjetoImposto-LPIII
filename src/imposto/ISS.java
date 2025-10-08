package imposto;

public class ISS implements Imposto {
    private double aliquota;

    public ISS(double aliquota) {
        this.aliquota = aliquota;
    }

    @Override
    public double calcular(double valorServico) {
        return valorServico * aliquota;
    }
}
