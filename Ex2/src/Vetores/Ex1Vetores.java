
package Vetores;
import java.util.Scanner;
public class Ex1Vetores {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros;
        int total=5;
        numeros = new int[total];
        int i;

        for (i=0;i<total;i++) {
            System.out.print("Digite o " + (i+1) + "o valor do vetor");
            numeros[i] = sc.nextInt();
        }
        System.out.println("\nConteudo do vetor: ");
        for (i=total-1;i>=0;i--) { //IMPRIME EM ORDEM INVERSA
            System.out.print(numeros[i] + "|");
        }

    }
}
