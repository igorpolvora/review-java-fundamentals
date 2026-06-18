package EstruturaCondicional;

import java.util.Scanner;

public class Exame02 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        String diaSemana;
        int x = sc.nextInt();

        switch (x) {
            case 1:
                diaSemana = "Domingo";
                break;
            case 2:
                diaSemana = "Segunda-feira";
                break;
            case 3:
                diaSemana = "Terça-feira";
                break;
            case 4:
                diaSemana = "Quarta-feira";
                break;
            case 5:
                diaSemana = "Quinta-feira";
                break;
            case 6:
                diaSemana = "Sexta-feira";
                break;
            case 7:
                diaSemana = "Sábado";
                break;
            default:
                diaSemana = "Valor inválido!";
        }

        System.out.println("O dia da semana é: " + diaSemana);
        sc.close();
    }
}
