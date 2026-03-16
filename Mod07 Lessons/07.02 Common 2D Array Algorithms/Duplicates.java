/**
 * Finding the presence or absence of duplicates in a row, column, or entire 2D array.
 *
 * @author APCS Team
 * @version 2025
 */
public class Duplicates
{
    //checks if a row has duplicate values
    public static boolean hasDuplicatesRow(int[][] table, int row)
    {
        boolean isDuplicate = false;

        for (int i = 0; i < table[0].length; i++)
        {
            for (int j = i + 1; j < table[0].length; j++)
            {
                if (table[row][i] == table[row][j])
                {
                    isDuplicate = true;
                }
            }
        }
        return isDuplicate;
    }

    //checks if a column has duplicate values
    public static boolean hasDuplicatesColumn(int[][] table, int col)
    {
        for (int i = 0; i < table.length; i++)
        {
            for (int j = i + 1; j < table.length; j++)
            {
                if (table[i][col] == table[j][col])
                {
                    return true;
                }
            }
        }
        return false;
    }

    //checks if a 2D array has duplicate values
    public static boolean hasDuplicatesArray(int[][] table)
    {
        boolean isDuplicate = false;

        for (int row = 0; row < table.length; row++)
        {
            for (int col = 0; col < table[0].length; col++)
            {
                for (int row2 = row; row2 < table.length; row2++)
                {
                    for (int col2 = col + 1; col2 < table[0].length; col2++)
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

    public static void main(String [] args)
    {
        int [][] attendance =
            {
                {100, 400, 250, 250},
                {250, 425, 175, 100},
                {300, 225, 300, 125},
                {300, 250, 100, 350}
            };

        int row = 0;
        int col = 0;

        //outputs 2D array
        for(int [] attend : attendance)
        {
            for(int a : attend)
            {
                System.out.printf("%7d", a);
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("The 2D array has duplicates in row " + row + ": " + hasDuplicatesRow(attendance, row));
        System.out.println("The 2D array has duplicates in column " + col + ": " + hasDuplicatesColumn(attendance, col));
        System.out.println("The 2D array has duplicates: " + hasDuplicatesArray(attendance));

    }
}
