package LinguagemUm;

import java.util.Scanner;

public class Ex4 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1, num2;
        System.out.print("Digite o primeiro número: ");
        num1 = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        num2 = sc.nextInt();

        int soma = num1 + num2;
        int sub = num1 - num2;
        int div = num1 / num2;
        int multi = num1 * num2;

        int escolha;
        do {
            System.out.println("""
            Escolha a operação.\s  
            ----Digite----         
            1 para Soma            
            2 para subtrair        
            3 para dividir         
            4 para multiplicação.\s
            5 para todos. 
            6 para sair.\s""");
            escolha = sc.nextInt();

            if (escolha == 1) {                                                    
                System.out.println("A Soma é: " + soma);
            } else if (escolha == 2) {
                System.out.println("A Subtração é: " + sub);
            } else if (escolha == 3) {
                System.out.println("A Divisão é: " + div);
            } else if (escolha == 4) {
                System.out.println("A multiplicação é: " + multi);
            } else if (escolha == 5) {
                System.out.println("----Resultados----" +
                        "\nSoma:" + soma +
                        "\nSubtração: " + sub +
                        "\nDivisão: " + div +
                        "\nMultiplicação: " + multi);
            } else if (escolha == 6) {
                System.out.println("Saindo...");
            } else {
                System.out.println("Entrada inválida! ");
            }

        }   while (escolha != 6);
    }
}