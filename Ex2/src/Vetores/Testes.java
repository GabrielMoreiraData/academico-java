//Decidir o tamnho do vetor, ler os valores solicitados e
// imprimir ao usuário
package Vetores;
import java.util.Scanner;
public class Testes {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros;
        int total;
        int i;

        System.out.print("Digite o tamanho do vetor: ");
            total = sc.nextInt();
        numeros = new int[total];

        for (i=0;i<total;i++) {
            System.out.print("Digite o " + (i+1) + "o valor do vetor: ");
            numeros[i] = sc.nextInt();
        }
            System.out.println("\nConteudo do vetor: ");
        for (i=0;i<total;i++) {
            System.out.print(numeros[i] + "|");
        }
    }
}


