package exercicios.java.exerciciosWhile;

import java.util.Scanner;

public class ex06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        
        int soma = 0;
        int contador = 0;
        
        while(num != -1) {
            soma += num;
            contador++;
            
            num = sc.nextInt();
        }

        int media = soma / contador;
        System.out.println(media);

        sc.close();
    }
}
