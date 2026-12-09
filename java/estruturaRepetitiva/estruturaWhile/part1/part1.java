import java.util.Scanner;

public class part1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int soma = 0;
        while (num != 0) {
            soma = soma + num;
            num = sc.nextInt();
        }
        System.out.println(soma);

        sc.close();
    }
}
