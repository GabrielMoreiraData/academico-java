package atép2;
import java.util.Scanner;
public class Ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 2 notas: ");
        int nota1 = sc.nextInt(), nota2 = sc.nextInt();


        System.out.println("Digite A para Calcular a média Aritimética\n" +
                "Digite P para calcular a média Ponderada");
        char escolha = sc.next().toUpperCase().charAt(0);

        if (escolha == 'A') {
            double resultado = mediaAritimetica(nota1, nota2);
            System.out.println("Resultado: " + resultado);
        } else if (escolha == 'P') {
            double resultado = mediaPonderada(nota1, nota2);
            System.out.println("Resultado: " + resultado);
        }   else {
            System.out.println("Entrada invalida! ");
        }

    }

    public static double mediaAritimetica(int nota1, int nota2) {
        return (nota1 + nota2) / 2;
    }

    public static double mediaPonderada(int nota1, int nota2) {
        return (nota1 * 0.7) + (nota2 * 0.3);
    }
}