/**
 * 07.03 Introduction to Recursion - Tracing practice
 * countDown(n) prints n, n-1, ... 1, then "Go!"
 * Trace to see the order of print statements (wind down) and then return (unwind).
 */
public class CountDown {

    public static void countDown(int n) {
        if (n <= 0) {
            System.out.println("Go!");
            return;
        }
        System.out.println(n);
        countDown(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("countDown(3):");
        countDown(3);
    }
}
