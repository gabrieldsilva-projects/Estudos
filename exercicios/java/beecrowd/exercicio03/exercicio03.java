package exercicios.java.beecrowd.exercicio03;

import java.util.Scanner;
import java.util.Locale;
public class exercicio03 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        double count = Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2);
        double countTot = Math.sqrt(count);
        System.out.printf("%.4f%n", countTot);

        sc.close();
    }
}
