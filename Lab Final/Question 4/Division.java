import java.util.*;

public class Division {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException");
        } catch (InputMismatchException e) {
            System.out.println("InputMismatchException");
        } finally {
            System.out.println("Program Execution Completed");
        }
    }
}
