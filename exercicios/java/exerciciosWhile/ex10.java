package exercicios.java.exerciciosWhile;

import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pares = 0;
        int impares = 0;

        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        while (num != 0) {
            if (num % 2 == 0) {
                pares++;
            } else {
                impares++;
            }

            System.out.print("Digite outro número: ");
            num = sc.nextInt();
        }

        System.out.println("Quantidade de pares: " + pares);
        System.out.println("Quantidade de ímpares: " + impares);

        sc.close();
    }
}