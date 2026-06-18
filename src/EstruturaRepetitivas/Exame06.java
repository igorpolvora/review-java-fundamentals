package EstruturaRepetitivas;

import java.util.Scanner;

public class Exame06 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int alcool = 0;
        int gasolina = 0;
        int diesel = 0;

        int type = sc.nextInt();
        
        while (type != 4) {
            if (type == 1) {
                alcool++;
            } else if (type == 2) {
                gasolina++;
            } else if (type == 3) {
                diesel++;
            }

            type = sc.nextInt();
        }

        System.out.println("Muito Obrigado");
        System.out.println("Alcool: " + alcool);
        System.out.println("Gasolina: " + gasolina);
        System.out.println("Diesel: " + diesel);

        sc.close();
    }

}
