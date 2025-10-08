package principal;

import imposto.*;
import java.util.*;

public class ProjetoImposto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== PROJETOIMPOSTO ===");
        System.out.print("Digite o valor base do produto/serviço: ");
        double valor = sc.nextDouble();

        System.out.print("Digite a margem de lucro (%): ");
        double lucro = sc.nextDouble() / 100;

        // Criação dos impostos via Factory
        Map<String, Object> paramsIPI = Map.of("frete", 50.0, "seguro", 20.0);
        Imposto ipi = ImpostoFactory.criarImposto("IPI", paramsIPI);

        Map<String, Object> paramsICMS = Map.of("ufOrigem", "SP", "ufDestino", "RJ");
        Imposto icms = ImpostoFactory.criarImposto("ICMS", paramsICMS);

        Map<String, Object> paramsISS = Map.of("aliquota", 0.04);
        Imposto iss = ImpostoFactory.criarImposto("ISS", paramsISS);

        // Cálculo total de impostos
        double valorIPI = ipi.calcular(valor);
        double valorICMS = icms.calcular(valor);
        double valorISS = iss.calcular(valor);

        double totalImpostos = valorIPI + valorICMS + valorISS;
        double valorLucro = valor * lucro;
        double precoFinal = valor + totalImpostos + valorLucro;

        System.out.println("\n--- RESULTADOS ---");
        System.out.printf("Valor Base: R$ %.2f%n", valor);
        System.out.printf("IPI: R$ %.2f%n", valorIPI);
        System.out.printf("ICMS: R$ %.2f%n", valorICMS);
        System.out.printf("ISS: R$ %.2f%n", valorISS);
        System.out.printf("Lucro: R$ %.2f%n", valorLucro);
        System.out.printf("Preço Final: R$ %.2f%n", precoFinal);

        sc.close();
    }
}
