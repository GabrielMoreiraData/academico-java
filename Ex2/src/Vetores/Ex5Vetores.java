// Escreva um programa para armazenar 50 números
//inteiros em um vetor. Ao final mostrar apenas os
//números positivos contidos no vetor

package Vetores;
import java.util.Scanner;

public class Ex5Vetores {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        int total = 50;
        double[] vetor = new double[total];

        int i;

        for (i = 0; i < total; i++) {
            System.out.print("Digite o " + (i + 1) + "o valor do vetor: ");
            vetor[i] = sc.nextInt();
        }


        System.out.println("\nNumeros positivos do vetor: ");
        for (i = 1;i < total; i++) { // percorre o vet
            if (vetor[i] >= 0) { //aplica logica pedida no ex (MOSTRA APENAS NUMEROS POSITIVOS)
                System.out.print(vetor[i] + "|");
                }
            }
        }
    }

