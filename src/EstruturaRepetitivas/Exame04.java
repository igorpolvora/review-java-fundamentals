package EstruturaRepetitivas;

import java.util.Scanner;

public class Exame04 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a senha: ");
        int passowrd = sc.nextInt();

        while (passowrd != 2002) {
            System.out.print("Digite a senha novamente: ");
            passowrd = sc.nextInt();
            if (passowrd != 2002) {
                System.out.println("Senha Invalida");
            }
                
        }
        
        System.out.println("Acesso Permitido");
        sc.close();
    }
}
