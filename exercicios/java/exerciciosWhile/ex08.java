package exercicios.java.exerciciosWhile;

import java.util.Scanner;

public class ex08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int num = sc.nextInt();
        int div = 2;

        if (num <= 0) {
            System.out.println("Digite um número inteiro positivo.");
        } else {
            System.out.println("Divisores positivos:");
            System.out.println(1);

            while (div <= num) {
                if (num % div == 0) {
                    System.out.println(div);
                }
                div++;
            }
        }

        sc.close();
    }
    
}
