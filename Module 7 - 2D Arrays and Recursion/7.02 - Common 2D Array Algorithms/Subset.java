/**
 * Algorithms on a subset of a 2D array (min, max, sum, avg, match checks, duplicates).
 *
 * @author APCS Team
 * @version 2025
 */
public class Subset
{
    public static int findMin(int[][] table, int startRow, int endRow, int startCol, int endCol)
    {
        int min = Integer.MAX_VALUE;
        for (int row = startRow; row <= endRow; row++)
        {
            for (int col = startCol; col <= endCol; col++)
            {
                if (table[row][col] < min)
                {
                    min = table[row][col];
                }
            }
        }
        return min;
    }

    public static int findMax(int[][] table, int startRow, int endRow, int startCol, int endCol)
    {
        int max = Integer.MIN_VALUE;
        for (int row = startRow; row <= endRow; row++)
        {
            for (int col = startCol; col <= endCol; col++)
            {
                if (table[row][col] > max)
                {
                    max = table[row][col];
                }
            }
        }
        return max;
    }

    public static int findSum(int[][] table, int startRow, int endRow, int startCol, int endCol)
    {
        int sum = 0;
        for (int row = startRow; row <= endRow; row++)
        {
            for (int col = startCol; col <= endCol; col++)
            {
                sum += table[row][col];
            }
        }
        return sum;
    }

    public static double findAvg(int[][] table, int startRow, int endRow, int startCol, int endCol)
    {
        int sum = 0;
        int count = 0;
        for (int row = startRow; row <= endRow; row++)
        {
            for (int col = startCol; col <= endCol; col++)
            {
                sum += table[row][col];
                count++;
            }
        }
        return count == 0 ? 0 : (double) sum / count;
    }

    public static boolean hasAtLeastOneMatch(int[][] table, int startRow, int endRow, int startCol, int endCol, int value)
    {
        for (int row = startRow; row <= endRow; row++)
        {
            for (int col = startCol; col <= endCol; col++)
            {
                if (table[row][col] == value)
                {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean hasAllMatch(int[][] table, int startRow, int endRow, int startCol, int endCol, int value)
    {
        for (int row = startRow; row <= endRow; row++)
        {
            for (int col = startCol; col <= endCol; col++)
            {
                if (table[row][col] != value)
                {
                    return false;
                }
            }
        }
        return true;
    }

    public static int countMatches(int[][] table, int startRow, int endRow, int startCol, int endCol, int value)
    {
        int count = 0;
        for (int row = startRow; row <= endRow; row++)
        {
            for (int col = startCol; col <= endCol; col++)
            {
                if (table[row][col] == value)
                {
                    count++;
                }
            }
        }
        return count;
    }

    public static boolean hasDuplicates(int[][] table, int startRow, int endRow, int startCol, int endCol)
    {
        boolean isDuplicate = false;

        for (int row = startRow; row <= endRow; row++)
        {
            for (int col = startCol; col <= endCol; col++)
            {
                for (int row2 = row; row2 <= endRow; row2++)
                {
                    int startCol2;
                    if (row2 == row)
                    {
                        startCol2 = col + 1;
                    }
                    else
                    {
                        startCol2 = startCol;
                    }
                    for (int col2 = startCol2; col2 <= endCol; col2++)
                    {
                        if (table[row][col] == table[row2][col2])
                        {
                            isDuplicate = true;
                        }
                    }
                }
            }
        }
        return isDuplicate;
    }

    public static void printOutput(int[][] table, String[] columnHeadings, String[] rowLabels)
    {
        // Print column headings
        System.out.printf("%-10s", ""); // Empty space before column headings
        for (String c : columnHeadings)
        {
            System.out.printf("%-10s", c);
        }
        System.out.println();

        // Print table values with row labels
        for (int i = 0; i < table.length; i++)
        {
            System.out.printf("%-10s", rowLabels[i]); // Print row label
            for (int j = 0; j < table[0].length; j++)
            {
                System.out.printf("%-10d", table[i][j]); // Print table value
            }
            System.out.println();
        }
    }

    public static void main(String [] args)
    {
        int [][] unitsSold =
            {
                {100, 100, 250, 250},
                {250, 425, 175, 100},
                {300, 225, 300, 125},
                {300, 250, 100, 350}
            };

        String [] months = {"Jan", "Feb", "Mar", "Apr"};
        String [] cars = {"Trucks", "Cars", "EVs", "SUVs"};

        int sRow = 0;
        int eRow = 2;
        int sCol = 0;
        int eCol = 1;

        printOutput(unitsSold, months, cars);
        System.out.println();

        System.out.println("The minimum value in the subset is: " + findMin(unitsSold, sRow, eRow, sCol, eCol));
        System.out.println("The maximum value in the subset is: " + findMax(unitsSold, sRow, eRow, sCol, eCol));
        System.out.println("The sum of the subset is: " + findSum(unitsSold, sRow, eRow, sCol, eCol));
        System.out.println("The average of the subset is: " + findAvg(unitsSold, sRow, eRow, sCol, eCol));
        System.out.println("At least one value in the subset matches 100: " + hasAtLeastOneMatch(unitsSold, sRow, eRow, sCol, eCol, 100));
        System.out.println("All of the subset matches 100: " + hasAllMatch(unitsSold, sRow, eRow, sCol, eCol, 100));
        System.out.println("The number of occurances of 100 in the subset: " + countMatches(unitsSold, sRow, eRow, sCol, eCol, 100));
        System.out.println("The subset has duplicates: " + hasDuplicates(unitsSold, sRow, eRow, sCol, eCol));

    }
}
