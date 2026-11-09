package LinguagemUm;

import java.util.Scanner;

public class Ex3A7 {
    public void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite 2 números: ");
        int nota1 = sc.nextInt(), nota2 = sc.nextInt();

        System.out.println("Digite (A) para calcular a média Aritimética\n" +
                "Digite (P) para calcular a média Ponderada");
        char xx = sc.next().charAt(0);

        if (xx == 'A' || xx == 'a') {
                double aritimetica = calcularMedia(nota1, nota2, xx);
                System.out.println("A média Aritmética é: " + aritimetica);

        } else if (xx == 'P' || xx == 'p') {
            double ponderada = calcularMedia(nota1, nota2, xx);
            System.out.println("A média ponderada é: " + ponderada);
        }
        sc.close();
    }

    public static double calcularMedia(int nota1, int nota2, char xx) {

        if (xx == 'A' || xx == 'a') {
            double aritimetica = (nota1 + nota2) / 2.0;
            return aritimetica;
        }
        else if (xx == 'P' || xx == 'p') {
            double ponderada = (nota1 * 0.7) + (nota2 * 0.3);
            return ponderada;
    }
        return 0;
    }
}

