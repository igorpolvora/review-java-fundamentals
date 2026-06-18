package EstruturaSequencial;

import java.util.Scanner;

public class Exame01 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int resultado = a + b;

        System.out.println("O resultado da soma é: " + resultado);

        sc.close();
    }
}