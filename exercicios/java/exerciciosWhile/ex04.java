package exercicios.java.exerciciosWhile;

import java.util.Scanner;

public class ex04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 0;
        int soma = 0;

        while (contador < 5) {
            System.out.println("Digite um número:");
            int num = sc.nextInt();

            soma += num;
            contador++;
        }

        System.out.println("Soma: " + soma);
        sc.close();
    }
}
