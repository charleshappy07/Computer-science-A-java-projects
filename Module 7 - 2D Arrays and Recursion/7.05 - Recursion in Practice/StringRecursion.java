/**
 * 07.05 Recursion in Practice - Recursive string methods.
 * Length, reverse (lesson style), and palindrome. Trace using S-S-S:
 * simplify down to base case, then solve on the way back up.
 *
 * @author APCS Team
 * @version 2025
 */
public class StringRecursion {

    /** Recursive length: 0 for empty string, else 1 + length of rest. */
    public static int recLength(String s) {
        if (s.equals(""))
            return 0;
        return 1 + recLength(s.substring(1));
    }

    /** Lesson-style reverseString: base case length 0; else reverse(rest) + first char. */
    public static String reverseString(String s) {
        if (s.length() == 0) {
            return "";
        }
        String firstChar = s.substring(0, 1);
        String reverseRest = reverseString(s.substring(1));
        return reverseRest + firstChar;
    }

    /** Same idea, shorter form: reverse(rest) + first character. */
    public static String reverse(String s) {
        if (s.length() <= 1)
            return s;
        return reverse(s.substring(1)) + s.charAt(0);
    }

    /** Recursive palindrome: compare first and last, then check middle. */
    public static boolean isPalindrome(String s) {
        if (s.length() <= 1)
            return true;
        if (s.charAt(0) != s.charAt(s.length() - 1))
            return false;
        return isPalindrome(s.substring(1, s.length() - 1));
    }

    public static void main(String[] args) {
        String word = "hello";
        System.out.println("recLength(\"" + word + "\") = " + recLength(word));   // 5
        System.out.println("reverseString(\"" + word + "\") = " + reverseString(word)); // olleh
        System.out.println("reverse(\"radar\") = " + reverse("radar"));           // radar

        String pal = "racecar";
        System.out.println("\nisPalindrome(\"" + pal + "\") = " + isPalindrome(pal));   // true
        System.out.println("isPalindrome(\"rider\") = " + isPalindrome("rider"));        // false
    }
}
