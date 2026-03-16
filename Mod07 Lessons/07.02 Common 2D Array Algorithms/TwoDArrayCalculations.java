/**
 * 2D array calculations: min, max, sum, average for the entire array.
 *
 * @author APCS Team
 * @version 2025
 */
public class TwoDArrayCalculations
{
    public static void main(String [] args)
    {
        //2D array
        int [][] numbers = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
            };

        //2D array variables
        int minInArray = Integer.MAX_VALUE;
        int maxInArray = Integer.MIN_VALUE;
        double countInArray = 0.0;
        int totalInArray = 0;
        double avgInArray = 0.0;

        //2D Array Calculations
        for(int i = 0; i < numbers.length; i++)
        {
            for(int j = 0; j < numbers[0].length; j++)
            {
                //finds the minimum value in a 2D array
                if(numbers[i][j] < minInArray)
                {
                    minInArray = numbers[i][j];
                }
                //finds the maximum value in a 2D array
                if(numbers[i][j] > maxInArray)
                {
                    maxInArray = numbers[i][j];
                }
                //finds the total and count in a 2D array
                totalInArray += numbers[i][j];
                countInArray++;
            }
        }

        //finds the average in a 2D array
        avgInArray = totalInArray / countInArray;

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

        System.out.println("2D Array Calculations");
        System.out.println("================================");
        System.out.println("The minimum value in the 2D Array is " + minInArray + ".");
        System.out.println("The maximum value in the 2D Array is " + maxInArray + ".");
        System.out.println("The total in the 2D Array is " + totalInArray + ".");
        System.out.println("The average in the 2D Array is " + avgInArray + ".");
        System.out.println();

    }
}
