package exercicios.java.exerciciosWhile;

import java.util.Scanner;

public class ex15 {
    public static void main(String[] args) {
        System.out.println("Menu:");
        System.out.println("1. Somar dois números");
        System.out.println("2. Subtrair dois números");
        System.out.println("3. Sair");

        Scanner sc = new Scanner(System.in);
        int opcao = sc.nextInt();

        int num1;
        int num2;

        while (opcao != 3) {
            if (opcao == 1) {
                System.out.print("Informe o primeiro número: ");
                num1 = sc.nextInt();
                System.out.print("Informe o segundo número: ");
                num2 = sc.nextInt();
                int result = num1 + num2;
                System.out.printf("A soma é %d%n", result);
            } else if (opcao == 2) {
                System.out.print("Informe o primeiro número: ");
                num1 = sc.nextInt();
                System.out.print("Informe o segundo número: ");
                num2 = sc.nextInt();
                int result = num1 - num2;
                System.out.printf("A subtração é %d%n", result);

            }

            System.out.println("\nMenu:");
            System.out.println("1. Somar dois números");
            System.out.println("2. Subtrair dois números");
            System.out.println("3. Sair");
            opcao = sc.nextInt();

        }
        System.out.println("Programa encerrado!");
        sc.close();

    }
}
