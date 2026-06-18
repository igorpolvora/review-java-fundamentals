package EstruturaSequencial;

import java.util.Locale;
import java.util.Scanner;

public class Exame05 {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int codigoPeca1 = sc.nextInt();
        int quantidadePeca1 = sc.nextInt();
        double valorUnitarioPeca1 = sc.nextDouble();

        int codigoPeca2 = sc.nextInt();
        int quantidadePeca2 = sc.nextInt();
        double valorUnitarioPeca2 = sc.nextDouble();

        double valorTotalPeca1 = quantidadePeca1 * valorUnitarioPeca1;
        double valorTotalPeca2 = quantidadePeca2 * valorUnitarioPeca2;

        double valorTotal = valorTotalPeca1 + valorTotalPeca2;

        System.out.printf("VALOR A PAGAR: R$ %.2f%n", valorTotal);
        System.out.println("CODIGO USADOS: " + codigoPeca1 + " e " + codigoPeca2);


        sc.close();
    }
}