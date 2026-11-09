//Crie um programa em linguagem Java para inserir
//dados em um vetor A de 30 posições de inteiros. Os
//números inteiros que serão armazenados no vetor só
//podem ser divisíveis por 5 (números que divididos
//por 5 terão resto igual a zero). Ao final mostrar o
//vetor A, e mostrar se o usuário digitou números não
//divisíveis por 5 e a respectiva quantidade.
package Vetores;

import java.util.Scanner;

public class Ex7Vetores {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        int total = 3;
        int[] a = new int[total];

        int divs = 0;

        for (int i=0;i<total;i++) {
            System.out.print("Digite o " + (i+1) + "º valor do vetor A: "); // OCUPANDO O VETOR
            a[i] = sc.nextInt();
        }
        for (int i = 0; i< a.length; i++) {
            if (a[i] % 5 == 0) {
                divs++;
            }
        }

        System.out.println("Vetor: ");

        for (int i = 0;i<total; i++) {
            System.out.print(a[i] + "|");
            }
        System.out.println("\nQuantidade de divisiveis por 5 digitado: " + divs);
        }
    }