package atép2;
import java.util.Scanner;
public class rpd {
    public void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite 2 Números: ");

        int nume1 = sc.nextInt();
        int nume2 = sc.nextInt();

        somarLol(nume1, nume2);

        int soma = soma(nume1, nume2,sc);

    }
    public static void somarLol(int num1, int num2) {
            System.out.println(num1 + num2);


    }

    public static int soma(int nume1, int nume2, Scanner sc) {
        int soma = nume1 + nume2;

        return soma;
    }
}
