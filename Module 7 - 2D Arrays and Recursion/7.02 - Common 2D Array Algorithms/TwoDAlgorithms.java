/**
 * 07.02 Common 2D Array Algorithms - Practice
 * Demonstrates: sum of all, min/max, row sums, column sums.
 */
public class TwoDAlgorithms {

    /** Returns the sum of all elements in the 2D array. */
    public static int sumAll(int[][] grid) {
        int total = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                total += grid[row][col];
            }
        }
        return total;
    }

    /** Returns the maximum value in the 2D array. */
    public static int findMax(int[][] grid) {
        int max = grid[0][0];
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] > max) {
                    max = grid[row][col];
                }
            }
        }
        return max;
    }

    /** Returns the minimum value in the 2D array. */
    public static int findMin(int[][] grid) {
        int min = grid[0][0];
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] < min) {
                    min = grid[row][col];
                }
            }
        }
        return min;
    }

    /** Prints the sum of each row. */
    public static void printRowSums(int[][] grid) {
        for (int row = 0; row < grid.length; row++) {
            int rowSum = 0;
            for (int col = 0; col < grid[row].length; col++) {
                rowSum += grid[row][col];
            }
            System.out.println("Row " + row + " sum: " + rowSum);
        }
    }

    /** Prints the sum of each column. */
    public static void printColSums(int[][] grid) {
        for (int col = 0; col < grid[0].length; col++) {
            int colSum = 0;
            for (int row = 0; row < grid.length; row++) {
                colSum += grid[row][col];
            }
            System.out.println("Column " + col + " sum: " + colSum);
        }
    }

    public static void main(String[] args) {
        int[][] data = {
            { 10, 20, 30 },
            { 40, 50, 60 },
            { 70, 80, 90 }
        };

        System.out.println("Grid:");
        for (int[] row : data) {
            for (int val : row) System.out.print(val + "\t");
            System.out.println();
        }
        System.out.println();

        System.out.println("Sum of all: " + sumAll(data));
        System.out.println("Max: " + findMax(data));
        System.out.println("Min: " + findMin(data));
        System.out.println();
        System.out.println("Row sums:");
        printRowSums(data);
        System.out.println("Column sums:");
        printColSums(data);
    }
}
