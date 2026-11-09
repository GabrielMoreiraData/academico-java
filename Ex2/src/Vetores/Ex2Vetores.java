

package Vetores;

import java.util.Scanner;

public class Ex2Vetores {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int i;

        int[] vetor;
        int total=15;

        vetor = new int[total];

        int[] vetormult;
        vetormult = new int[total];

        for (i=0;i<total;i++) {
            System.out.print("Digite o " + (i+1) + "o valor do Vetor Principal: ");
            vetor[i] = sc.nextInt();
            vetormult[i] = vetor[i]*3; // multiplica o vetor inserido por 3
        }
        System.out.println("Valor do vetor digitado * por 3: ");
        for (i=0;i<total;i++) {
            System.out.print(vetormult[i] + "|");
        }
    }
}
