/**
 * Row calculations: min, max, sum, average for a specified row.
 *
 * @author APCS Team
 * @version 2025
 */
public class RowCalculations
{
    public static void main(String [] args)
    {
        //2D array
        int [][] numbers = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
            };

        //row variables
        int row = 0;
        int minInRow = Integer.MAX_VALUE;
        int maxInRow = Integer.MIN_VALUE;
        double countInRow = 0.0;
        int totalInRow = 0;
        double avgInRow = 0.0;

        //calculations by row
        for(int i = 0; i < numbers[0].length; i++)
        {
            //finds the min value in a row
            if(numbers[row][i] < minInRow)
            {
                minInRow = numbers[row][i];
            }
            //finds the max value in a row
            if(numbers[row][i] > maxInRow)
            {
                maxInRow = numbers[row][i];
            }
            //finds the sum and count in a row
            totalInRow += numbers[row][i];
            countInRow++;
        }
        //finds the average of a row
        avgInRow = totalInRow / countInRow;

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

        System.out.println("Row Calculations");
        System.out.println("================================");
        System.out.println("The minimum value in row " + row + " is " + minInRow + ".");
        System.out.println("The maximum value in row " + row + " is " + maxInRow + ".");
        System.out.println("The total in row " + row + " is " + totalInRow + ".");
        System.out.println("The average in row " + row + " is " + avgInRow + ".");
        System.out.println();

    }
}
