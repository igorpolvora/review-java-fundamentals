package EstruturaRepetitivas;

import java.util.Scanner;

public class Exame11 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            
           int frist = i;
           int second = (int) Math.pow(i, 2);
           int third = (int) Math.pow(i, 3);

            System.out.printf("%d %d %d%n", frist, second, third);
        }

        sc.close();
    }
}