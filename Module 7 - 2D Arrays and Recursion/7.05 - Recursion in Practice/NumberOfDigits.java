/**
 * 07.05 Recursion in Practice - Count the number of digits in a non-negative integer.
 * Base case: n <= 9 → return 1.
 * Recursive case: 1 + numberOfDigits(n/10). Dividing by 10 removes one digit.
 *
 * Use the S-S-S Strategy to trace (e.g. for n = 43125):
 *   Simplify ↓: f(43125)=1+f(4312), f(4312)=1+f(431), ... f(4)<=9 → 1
 *   Solve ↑: 1+1=2, 1+2=3, 1+3=4, 1+4=5  →  result 5
 *
 * @author APCS Team
 * @version 2025
 */
public class NumberOfDigits {

    // Precondition: n is a non-negative integer
    public static int numberOfDigits(int n) {
        if (n <= 9) {
            return 1;
        } else {
            return 1 + numberOfDigits(n / 10);
        }
    }

    public static void main(String[] args) {
        System.out.println("numberOfDigits(43125) = " + numberOfDigits(43125));   // 5
        System.out.println("numberOfDigits(1987532) = " + numberOfDigits(1987532)); // 7
        System.out.println("numberOfDigits(9) = " + numberOfDigits(9));            // 1
        System.out.println("numberOfDigits(0) = " + numberOfDigits(0));            // 1
    }
}
