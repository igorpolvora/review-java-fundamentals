package EstruturaRepetitivas;

import java.util.Scanner;
import java.util.Locale;

public class Exame03 {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        char resposta;

        do {
            System.out.println("Digite a temperatura em Celsius: ");
            double temperatura = sc.nextDouble();
            double fahrenheit = (temperatura * 9.0 / 5.0) + 32.0;
            System.out.printf("Temperatura em Fahrenheit: %.2f%n", fahrenheit);
            System.out.println("Deseja repetir (s/n)?");
            resposta = sc.next().charAt(0);
        } while (resposta == 's' || resposta == 'S');

        sc.close();
    }
}