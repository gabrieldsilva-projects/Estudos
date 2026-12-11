package exercicios.java.exerciciosWhile;

import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro não negativo: ");
        int num = sc.nextInt();
        int result = 1;

        if (num < 0) {
            System.out.println("Não existe fatorial para números negativos.");
        } else {
            while (num > 1) {
                result *= num;
                num--;
            }

            System.out.println("Fatorial: " + result);
        }

        sc.close();
    }
}
