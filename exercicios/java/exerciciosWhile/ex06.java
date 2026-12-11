package exercicios.java.exerciciosWhile;

import java.util.Scanner;
import java.util.Locale;

public class ex06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        double nota = sc.nextDouble();

        double soma = 0;
        int contador = 0;

        while (nota != -1) {
            soma += nota;
            contador++;

            nota = sc.nextDouble();
        }

        if (contador == 0) {
            System.out.println(0.0);
        } else {
            double media = soma / contador;
            System.out.println(media);
        }

        sc.close();
    }
}
