package LinguagemUm;

import java.util.Scanner;

public class ex5 {
    public void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        int quantidadepar = 0;
        int quantidadeimp = 0;
        int vt;

        System.out.println("digite o tamanho do vetor: ");
            vt = sc.nextInt();

        int [] numeros = new int[vt];
        for (int i = 0; i <= vt; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
        }   for (int i = 0; i < 5; i++) {
            if (numeros[i] % 2 == 0) {
                quantidadepar++;
                System.out.println("O " + (i + 1) + "º número digitado (" + numeros[i] + ") é PAR.\nQuantidade de pares: " + quantidadepar);

            }   else {
                quantidadeimp++;
                System.out.println(quantidadeimp);
            }
        }


        /*System.out.print(Arrays.toString(numeros)); */



    }
}
