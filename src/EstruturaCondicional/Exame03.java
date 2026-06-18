package EstruturaCondicional;

import java.util.Locale;
import java.util.Scanner;

public class Exame03 {
    public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    double conta = 50.00;
    double consumo = sc.nextDouble();

    double valor = ( 100 > consumo ) ? conta : conta + (consumo - 100) * 2.00;

    System.out.println("O valor é: R$" + valor);

    sc.close();
    }
}
