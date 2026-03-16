/**
 * 07.05 Recursion in Practice - Greatest Common Divisor (Euclid's algorithm).
 * GCD(x, y) = largest integer that divides both. Recursive rules:
 *   - If x < y, then GCD(x, y) = GCD(y, x).
 *   - If y == 0, then GCD(x, y) = x (base case).
 *   - Otherwise GCD(x, y) = GCD(y, x % y).
 *
 * @author APCS Team
 * @version 2025
 */
public class GCD {

    // Precondition: x, y non-negative
    public static int gcd(int x, int y) {
        if (x < y) {
            return gcd(y, x);
        } else if (y == 0) {
            return x;
        } else {
            return gcd(y, x % y);
        }
    }

    public static void main(String[] args) {
        System.out.println("gcd(126, 90) = " + gcd(126, 90));   // 18
        System.out.println("gcd(90, 126) = " + gcd(90, 126));   // 18
        System.out.println("gcd(28, 63) = " + gcd(28, 63));     // 7
    }
}
