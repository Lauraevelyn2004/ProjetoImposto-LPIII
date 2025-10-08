package imposto;

import java.util.Map;

public class ImpostoFactory {
    public static Imposto criarImposto(String tipo, Map<String, Object> parametros) {
        switch (tipo.toUpperCase()) {
            case "IPI":
                return new IPI(
                        (double) parametros.getOrDefault("frete", 0.0),
                        (double) parametros.getOrDefault("seguro", 0.0)
                );
            case "ICMS":
                return new ICMS(
                        (String) parametros.getOrDefault("ufOrigem", "SP"),
                        (String) parametros.getOrDefault("ufDestino", "RJ")
                );
            case "ISS":
                return new ISS(
                        (double) parametros.getOrDefault("aliquota", 0.05)
                );
            default:
                throw new IllegalArgumentException("Tipo de imposto inválido: " + tipo);
        }
    }
}
