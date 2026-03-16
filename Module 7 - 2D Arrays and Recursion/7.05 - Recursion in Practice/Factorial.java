/**
 * 07.05 Recursion in Practice - Recursive factorial (Simplifying Arithmetic).
 * factorial(0) = 1; factorial(n) = n * factorial(n - 1).
 * Unwinding: 6*factorial(5) → 6*5*factorial(4) → ... → 6*5*4*3*2*1*1 = 720.
 *
 * @author APCS Team
 * @version 2025
 */
public class Factorial {

    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println("factorial(6) = " + factorial(6));   // 720
        System.out.println("factorial(0) = " + factorial(0));     // 1
    }
}
