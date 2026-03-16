/**
 * Column calculations: min, max, sum, average for a specified column.
 *
 * @author APCS Team
 * @version 2025
 */
public class ColumnCalculations
{
    public static void main(String [] args)
    {
        //2D array
        int [][] numbers = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
            };

        //column variables
        int col = 0;
        int minInColumn = Integer.MAX_VALUE;
        int maxInColumn = Integer.MIN_VALUE;
        double countInColumn = 0.0;
        int totalInColumn = 0;
        double avgInColumn = 0.0;

        //calculations by column
        for(int i = 0; i < numbers.length; i++)
        {
            //finds the minimum value in a column
            if(numbers[i][col] < minInColumn)
            {
                minInColumn = numbers[i][col];
            }
            //finds the maximum value in a column
            if(numbers[i][col] > maxInColumn)
            {
                maxInColumn = numbers[i][col];
            }
            //finds the total and count in a column
            totalInColumn += numbers[i][col];
            countInColumn++;
        }
        //finds the average in a column
        avgInColumn = totalInColumn / countInColumn;

        //prints output
        for(int [] num : numbers)
        {
            for(int n : num)
            {
                System.out.printf("%7d", n);
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("Column Calculations");
        System.out.println("================================");
        System.out.println("The minimum value in column " + col + " is " + minInColumn + ".");
        System.out.println("The maximum value in column " + col + " is " + maxInColumn + ".");
        System.out.println("The total in column " + col + " is " + totalInColumn + ".");
        System.out.println("The average in column " + col + " is " + avgInColumn + ".");

    }
}
