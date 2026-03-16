/**
 * 07.05 Recursion in Practice - Recursive Fibonacci.
 * F(0)=0, F(1)=1, F(n)=F(n-1)+F(n-2) for n>=2.
 * Trace the calls to see how the result is built from base cases.
 *
 * @author APCS Team
 * @version 2025
 */
public class Fibonacci {

    public static int fib(int n) {
        if (n <= 0) return 0;       // BASE CASE
        if (n == 1) return 1;       // BASE CASE
        return fib(n - 1) + fib(n - 2);   // RECURSIVE CASE (two calls)
    }

    public static void main(String[] args) {
        System.out.println("fib(0) = " + fib(0));   // 0
        System.out.println("fib(1) = " + fib(1));   // 1
        System.out.println("fib(2) = " + fib(2));   // 1
        System.out.println("fib(5) = " + fib(5));   // 5
        System.out.println("fib(7) = " + fib(7));   // 13
    }
}
