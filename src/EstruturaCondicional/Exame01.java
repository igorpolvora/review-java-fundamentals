package EstruturaCondicional;

import java.util.Locale;
import java.util.Scanner;

public class Exame01 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double quantidadeMinutos = sc.nextDouble();
        double valorMinuto = 2.00;

        if (quantidadeMinutos <= 100) {
            System.out.print("Valor a pagar: R$ 50,00");
        }
        else {
            double valorPagar = 50.00 + (quantidadeMinutos - 100) * valorMinuto;
            System.out.printf("Valor a pagar: R$ %.2f", valorPagar);
        }

        sc.close();
    }
}
