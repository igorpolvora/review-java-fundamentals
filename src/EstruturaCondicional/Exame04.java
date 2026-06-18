package EstruturaCondicional;

import java.util.Scanner;

public class Exame04 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int x = sc.nextInt();

        if (x < 0) {
            System.out.println("Negativo");
        } else{
            System.out.println("Não negativo");
        }
        sc.close();
    }

}
