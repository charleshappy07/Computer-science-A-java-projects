/**
 * 07.03 Introduction to Recursion - Tracing practice
 * factorial(n) = n * (n-1) * ... * 1  with factorial(0) = 1
 * Trace the recursive calls to see how the call stack builds and then unwinds.
 */
public class FactorialTrace {

    public static int factorial(int n) {
        if (n <= 1)           // BASE CASE
            return 1;
        return n * factorial(n - 1);   // RECURSIVE CASE
    }

    public static void main(String[] args) {
        System.out.println("factorial(5) = " + factorial(5));   // 120
        System.out.println("factorial(0) = " + factorial(0));   // 1
    }
}
