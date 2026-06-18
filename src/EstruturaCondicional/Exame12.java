package EstruturaCondicional;

import java.util.Scanner;

public class Exame12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double valor = sc.nextDouble();

        if (valor < 0.00 || valor >= 2000.00) {
            System.out.println("Valor inválido");
        } else if (valor < 2000.00) {
            System.out.println("Isento");
        } else if (valor >= 2000.00 && valor <= 3000.00) {
            double imposto = (valor - 2000.00) * 0.08;
            System.out.printf("R$ %.2f%n", imposto);
        } else if (valor > 3000.00 && valor <= 4500.00) {
            double imposto = (valor - 3000.00) * 0.18 + 1000.00 * 0.08;
            System.out.printf("R$ %.2f%n", imposto);
        } else {
            double imposto = (valor - 4500.00) * 0.28 + 1500.00 * 0.18 + 1000.00 * 0.08;
            System.out.printf("R$ %.2f%n", imposto);
        }

        sc.close();
    }

}