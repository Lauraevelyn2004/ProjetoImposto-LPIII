package imposto;

public class ICMS implements Imposto {
    private String ufOrigem;
    private String ufDestino;

    public ICMS(String ufOrigem, String ufDestino) {
        this.ufOrigem = ufOrigem;
        this.ufDestino = ufDestino;
    }

    @Override
    public double calcular(double valorProduto) {
        double aliquota;

        if (ufOrigem.equalsIgnoreCase("SP") && ufDestino.equalsIgnoreCase("RJ"))
            aliquota = 0.12;
        else if (ufOrigem.equalsIgnoreCase("SP") && ufDestino.equalsIgnoreCase("DF"))
            aliquota = 0.07;
        else
            aliquota = 0.10; // padrão genérico

        return valorProduto * aliquota;
    }
}
