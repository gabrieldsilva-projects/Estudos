package exercicios.java.exerciciosWhile;

import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int numSecret = 7;
        int count = 0;        
        while (num != numSecret) {
            
            System.out.print("Digite outro número: ");
            num = sc.nextInt();
            count++;

        }
        System.out.println("Número de tentativas: " + count);
        sc.close();
    }
}
