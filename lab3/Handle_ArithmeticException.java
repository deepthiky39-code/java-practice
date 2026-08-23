package lab3;
import java.util.Scanner;
public class Handle_ArithmeticException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        try {
            if (n == 0) {
                throw new ArithmeticException();
            }

            double reciprocal = 1.0 / n;
            System.out.println("Reciprocal = " + reciprocal);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException");
        }
    }
}
