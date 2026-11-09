package atép2;
import java.util.InputMismatchException;
import java.util.Scanner;
public class todasExc {

    public static int dividir (int a, int b ) throws ArithmeticException {
        return a / b;
    }

    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean sucess = false;
        do {
            try {
                System.out.print("Digite o numerador: ");
                int num1 = sc.nextInt();

                System.out.print("Digite o denominador");
                int num2 = sc.nextInt();

                int resultado = dividir(num1, num2);
                System.out.println("Result: " + resultado);

                sucess = true;

            } catch (InputMismatchException e) {
                System.out.println("Error: Write only INT!");
                sc.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("Error: Can't div 0!");
            } finally {
                System.out.println("Done!");
            }
        } while (!sucess);

        sc.close();
    }
}
