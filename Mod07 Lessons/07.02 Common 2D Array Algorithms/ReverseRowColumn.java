/**
 * Reversing the order of elements in a row or column.
 *
 * @author APCS Team
 * @version 2025
 */
public class ReverseRowColumn
{
    //reverse a row
    public static void reverseRow(String[][] array, int row)
    {
        int left = 0;
        int right = array[0].length - 1;
        while (left < right)
        {
            String temp = array[row][left];
            array[row][left] = array[row][right];
            array[row][right] = temp;
            left++;
            right--;
        }
    }

    //reverse a column
    public static void reverseColumn(String[][] array, int col)
    {
        int top = 0;
        int bottom = array.length - 1;
        while (top < bottom)
        {
            String temp = array[top][col];
            array[top][col] = array[bottom][col];
            array[bottom][col] = temp;
            top++;
            bottom--;
        }
    }

    //output
    public static void printOutput(String [][] array)
    {
        for(String [] arr : array)
        {
            for(String a : arr)
            {
                System.out.printf("%-15s", a);
            }
            System.out.println();
        }
    }

    public static void main(String [] args)
    {
        //2D array
        String [][] insects = {
                {"Butterfly", "Cicada", "Cricket", "Hornet"},
                {"Dragonfly", "Honey Bee", "Ladybug", "Termite"},
                {"Grasshopper", "Katydid", "Firefly", "Flea"},
                {"Wasp", "Mayfly", "Leafhopper", "Aphid"}
            };

        //output
        printOutput(insects);
        System.out.println();

        reverseRow(insects, 0);
        printOutput(insects);
        System.out.println();

        reverseColumn(insects, 1);
        printOutput(insects);
        System.out.println();
    }
}
