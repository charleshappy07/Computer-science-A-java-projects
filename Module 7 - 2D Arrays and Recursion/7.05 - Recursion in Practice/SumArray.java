/**
 * 07.05 Recursion in Practice - Recursive sum of array elements.
 * Base case: no more elements (index >= length) → return 0.
 * Recursive case: current element + sum of the rest.
 *
 * @author APCS Team
 * @version 2025
 */
public class SumArray {

    /** Returns the sum of elements in arr from index to the end. */
    public static int sumArray(int[] arr, int index) {
        if (index >= arr.length)    // BASE CASE
            return 0;
        return arr[index] + sumArray(arr, index + 1);   // RECURSIVE CASE
    }

    public static void main(String[] args) {
        int[] nums = { 3, 1, 4, 1, 5 };
        System.out.println("Array: { 3, 1, 4, 1, 5 }");
        System.out.println("Sum (from index 0) = " + sumArray(nums, 0));   // 14

        int[] single = { 7 };
        System.out.println("\nArray: { 7 }");
        System.out.println("Sum = " + sumArray(single, 0));   // 7

        int[] empty = {};
        System.out.println("\nEmpty array sum = " + sumArray(empty, 0));   // 0
    }
}
