package atép2;
import java.util.Scanner;
public class criandoNoMetodo {
    public void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int escolha;

        do {
            System.out.print("Digite uma opção (1 a 4): ");
            escolha = sc.nextInt();

            if (escolha == 1) {
                somar(sc);
            } else if (escolha == 2) {
                subtrair(sc);
            } else if (escolha == 3) {
                dividir(sc);
            } else if (escolha == 4) {
                multiplicar(sc);
            } else {
                System.out.println("Escolha inválida! 1 a 4 apenas.\n");
            }
        } while (escolha < 1 || escolha > 4);
    }

    public void somar(Scanner sc) {
        System.out.print("Digite um numero: ");
        int a = sc.nextInt();
        System.out.print("Digite outro numero: ");
        int b = sc.nextInt();

        System.out.print("Soma: " + (a + b));
    }
    public void subtrair(Scanner sc) {
        System.out.print("Digite um numero: ");
        int a = sc.nextInt();
        System.out.print("Digite um numero: ");
        int b = sc.nextInt();

        System.out.print("Subtração: " + (a - b));
    }
    public void dividir(Scanner sc) {
        System.out.print("Digite um numero: ");
        int a = sc.nextInt();
        System.out.print("Digite um numero: ");
        int b = sc.nextInt();

        System.out.print("Divisão: " + (a % b));
    }
    public void multiplicar(Scanner sc) {
        System.out.print("Digite um numero: ");
        int a = sc.nextInt();
        System.out.print("Digite um numero: ");
        int b = sc.nextInt();

        System.out.print("Divisão: " + (a * b));
    }

}
