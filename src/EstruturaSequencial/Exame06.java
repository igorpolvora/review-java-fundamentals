package EstruturaSequencial;

import java.util.Scanner;
import java.util.Locale;

public class Exame06 {
    public static void main(String[] args) {
       
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double valor1 = sc.nextDouble();
        double valor2 = sc.nextDouble();
        double valor3 = sc.nextDouble();

        double areaTriangulo = (valor1 * valor3) / 2;
        double areaCirculo = 3.14159 * Math.pow(valor3, 2);
        double areaTrapezio = ((valor1 + valor2) * valor3) / 2;
        double areaQuadrado = Math.pow(valor2, 2);

        System.out.printf("TRIANGULO: %.3f%n", areaTriangulo);
        System.out.printf("CIRCULO: %.3f%n", areaCirculo);
        System.out.printf("TRAPEZIO: %.3f%n", areaTrapezio);
        System.out.printf("QUADRADO: %.3f%n", areaQuadrado);

        sc.close();
    }
}
