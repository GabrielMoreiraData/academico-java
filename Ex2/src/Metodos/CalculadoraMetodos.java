package Metodos;
import java.util.Scanner;

public class CalculadoraMetodos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite dois números inteiros: ");
        int num1 = sc.nextInt(), num2 = sc.nextInt();
        //         nunca colocar tipo usado, apenas nome


        System.out.print("Qual operador deseja utilizar? " +
                "\n1 = Adição" +
                "\n2 = Subtração" +
                "\n3 = Divisão" +
                "\n4 = Multiplicação" +
                "\n5 = Todos\n");
        int escolha = sc.nextInt();

        if (escolha == 1) {
            System.out.println("A soma é: " + calcularSoma(num1, num2));
        } else if (escolha == 2) {
            System.out.println("A subtração é: " + calcularSubtracao(num1, num2));
        } else if (escolha == 3) {
            System.out.println("A divisão é: " + calcularDivisao(num1, num2));
        } else if (escolha == 4) {
            System.out.println("A multiplioacao é: " + calcularMultiplicacao(num1, num2));
        } else if (escolha == 5) {
            System.out.println("--Todos os cálculos--" +
                    "\nSoma: " + calcularSoma(num1, num2) +
                    "\nSubtração: " + calcularSubtracao(num1, num2) +
                    "\nDivisão: " + calcularDivisao(num1, num2) +
                    "\nMultiplicação: " + calcularMultiplicacao(num1, num2) + "\n");
        }
// Em caso de print, colocar +, nome do metodo, variaveis utilizadas (sem tipagem), com ().
//ex: sout("A multiplioacao é: " + calcularMultiplicacao(num1, num2));
//  bloco abaixo nao precisa se tiver sout.
        int soma = calcularSoma(num1, num2);
        int subtracao = calcularSubtracao(num1, num2);
        float divisao = calcularDivisao(num1, num2);
        int multiplicacao = calcularMultiplicacao(num1, num2);

        sc.close();
    }

    public static int calcularSoma(int num1, int num2) {
        int soma = num1 + num2;
        return soma;
    }

    public static int calcularSubtracao(int num1, int num2) {
        int subtracao = num1 - num2;
        return subtracao;
    }

    public static float calcularDivisao(int num1, int num2) {
        float divisao = num1 / num2;
        return divisao;
    }
    public static int calcularMultiplicacao(int num1, int num2) {
        int multiplicacao = num1 * num2;
        return multiplicacao;
    }
}
