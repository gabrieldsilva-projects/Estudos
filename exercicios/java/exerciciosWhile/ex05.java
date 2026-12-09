package exercicios.java.exerciciosWhile;

import java.util.Scanner;

public class ex05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int senha = sc.nextInt();

        while (senha != 1234) {
            senha = sc.nextInt();
        }
        System.out.println("Acesso Autorizado!");

        sc.close();
    }
}
