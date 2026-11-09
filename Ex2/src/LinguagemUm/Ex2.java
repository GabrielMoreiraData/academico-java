package LinguagemUm;

import java.util.Scanner;
public class Ex2 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1, num2;
        System.out.print("Digite o primeiro número: ");
        num1 = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        num2 = sc.nextInt();

        int soma = num1 + num2;
        int sub = num1 - num2;

        int escolha;
            System.out.println("Digite:\n1 para Somar os numeros\n2 para Subtrair os numeros");
        escolha = sc.nextInt();
        if (escolha == 1) {
            System.out.println(soma);
        } else {
            System.out.println("Subtração: "+ sub);
        }

    }
}