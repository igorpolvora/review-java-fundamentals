package EstruturaCondicional;

import java.util.Scanner;
import java.util.Locale;

public class Exame08 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double horaInicial = sc.nextDouble();
        double horaFinal = sc.nextDouble();

        double duracao = (horaFinal > horaInicial) ? horaFinal - horaInicial : 24 - (horaInicial - horaFinal);

        System.out.println("A duração do jogo foi de " + duracao + " horas.");

        sc.close();
    }

}