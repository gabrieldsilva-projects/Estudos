package exercicios.java.exerciciosWhile;

import java.util.Scanner;

public class ex09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        while (num <= 100) {
            System.out.println("Número inválido. Digite novamente:");
            System.out.print("Digite um número maior que 100: ");
            num = sc.nextInt();
        }

        System.out.println("Número válido.");

        sc.close();
    }
}
