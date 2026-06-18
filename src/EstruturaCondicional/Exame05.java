package EstruturaCondicional;

import java.util.Scanner;

public class Exame05 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int x = sc.nextInt();

        String resultado = (x < 0) ? "Negativo" : "Não negativo";
        System.out.println(resultado);
        sc.close();
    }

}
