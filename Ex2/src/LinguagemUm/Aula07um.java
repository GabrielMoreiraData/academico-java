package LinguagemUm;

import java.util.Scanner;

public class Aula07um {

    public void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite 2 números: ");
        int num1 = sc.nextInt(), num2 = sc.nextInt();

        int soma = calcularSoma(num1, num2);
        System.out.print("A soma é: " + soma);
    }

    public static int calcularSoma(int num1, int num2) {
        int soma = num1 + num2;
        return soma;
    }
}
