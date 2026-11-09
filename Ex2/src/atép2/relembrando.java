package atép2;
import java.util.Scanner;
public class relembrando {
    public void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int quantMet1 = 0;
        do {
            System.out.print("Digite um numero: ");
            n = sc.nextInt();
            if (n < 0 || n > 3) {
                System.out.println("Valor invalido.");
            }
        } while (n < 0 || n > 3);

        if (n == 1) {
            somarNumeros(sc, quantMet1);
        } else if (n == 2) {
            metodo2();

        }


    }

    public static void somarNumeros(Scanner sc, int quantMet1) {
        int[] vetor = new int[5];
        for (int i = 0; i < vetor.length; i++) {
            System.out.print("Digite o " + (i) + "º valor do vetor: ");
            vetor[i] = sc.nextInt();
        }
        for (int i = 0; i < vetor.length; i++) {
            if (i % 2 != 0 && vetor[i] % 2 == 0 && vetor[i] % 3 == 0) {
                quantMet1++;
            }
        }
        System.out.print("Quantidade de elementos que estão nos índices " +
                "ímpares e que são valores pares divisíveis por 3: " + quantMet1);
    }

    public static void metodo2() {
        double somaDezPrimeiros = 0;
        int numerador = 100;

        for (int denominador = 1; denominador <= 30; denominador++) {
            if (denominador % 2 != 0) {
                if (denominador == 1) {
                    System.out.print("+" + numerador + "/" + denominador);
                } else {
                    System.out.print(" + " + numerador + "/" + denominador);
                }

                if (denominador <= 10) {
                    somaDezPrimeiros = somaDezPrimeiros + ((double) numerador / denominador); // acumula
                }
            } else {
                System.out.print(" - " + numerador + "/" + denominador);
                if (denominador <= 10) {
                    somaDezPrimeiros = somaDezPrimeiros - ((double) numerador / denominador);
                }
            }
            numerador--;
        }
        System.out.println("\n\nA soma dos 10 primeiros elementos é: " + somaDezPrimeiros);
    }
}





