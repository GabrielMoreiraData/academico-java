package atép2;
import java.util.Scanner;
public class teste {
    public void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite 1 nota: ");
        double n1 = sc.nextDouble();
        System.out.print("Digite 1 nota: ");
        double n2 = sc.nextDouble();

        double mediaFinal = statusMedia(n1,n2);

    }

    public static double statusMedia(double n1, double n2) {
        double media = (n1 + n2) / 2.0;
        System.out.println("sua média é: " + media);
        return media;

    }
}


