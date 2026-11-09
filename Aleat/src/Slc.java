import java.util.Scanner;
public class Slc {
    public static void main(String[] args){
        int num1, num2;
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro numero: ");
        num1 = sc.nextInt();
        System.out.print("Digite o segundo numero: ");
        num2 = sc.nextInt();

        int soma = num1 + num2;
        int div = num1 / num2;
        int mult = num1 * num2;
        int sub = num1 - num2;

        System.out.print("Soma: " + soma + "\nDiv: " + div + "\nmultiplicação: " + mult + "\nsubtração: " + sub);

    }
}