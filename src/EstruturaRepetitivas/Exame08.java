package EstruturaRepetitivas;

import java.util.Scanner;

public class Exame08 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int intervalCount = 0;
        int outsideCount = 0;

        for (int i = 0; i < x; i++) {
            int num = sc.nextInt();
            if (num >= 10 && num <= 20) {
                intervalCount++;
            } else if (num < 10 || num > 20) {
                outsideCount++;
            }
             
        }

        System.out.println("Quantidade de números no intervalo: " + intervalCount);
        System.out.println("Quantidade de números fora do intervalo: " + outsideCount);

        sc.close();
    }
    
}
