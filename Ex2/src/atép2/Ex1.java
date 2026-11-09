package atép2;
import java.util.Scanner;
public class Ex1 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero (verificar se é impar" +
                "ou par): ");
        int num = sc.nextInt();

        verificarValor(num);
    }
    public static void verificarValor(int num) {
        if (num % 2 == 0) {
            System.out.println("Par! ");
        } else {
            System.out.println("Impar! ");
        }
    }
}
