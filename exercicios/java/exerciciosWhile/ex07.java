package exercicios.java.exerciciosWhile;

import java.util.Scanner;

public class ex07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int tabuada = 1;

        while (tabuada <= 10) {
            System.out.println(num + " x " + tabuada + " = " + (num * tabuada));
            tabuada++;
        }

        sc.close();
    }
}