package EstruturaCondicional;

import java.util.Scanner;

public class Exame09 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cod = sc.nextInt();
        int quantidade = sc.nextInt();
        double valorTotal = 0.0;

        switch (cod) {
            case 1:
                valorTotal = quantidade * 4.00;
                break;
            case 2:
                valorTotal = quantidade * 4.50;
                break;
            case 3:
                valorTotal = quantidade * 5.00;
                break;
            case 4:
                valorTotal = quantidade * 2.00;
                break;
            case 5:
                valorTotal = quantidade * 1.50;
                break;
            default:
                System.out.println("Código inválido");
                sc.close();
                return; // Encerra o programa se o código for inválido
        }
        System.out.printf("Total a pagar: R$ %.2f%n", valorTotal);
        sc.close();
    }

}
