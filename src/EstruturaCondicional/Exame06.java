package EstruturaCondicional;

import java.util.Scanner;

public class Exame06 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int x = sc.nextInt();

        String resultado = (x % 2 == 0) ? "Par" : "Ímpar";
        System.out.println(resultado);
        sc.close();
    }

}
