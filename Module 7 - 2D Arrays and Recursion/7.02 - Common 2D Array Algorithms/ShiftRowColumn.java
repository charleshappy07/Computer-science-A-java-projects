/**
 * Shifting elements in a row (left/right) or column (up/down).
 *
 * @author APCS Team
 * @version 2025
 */
public class ShiftRowColumn
{
    //shift a row to the left
    public static void shiftRowLeft(String[][] array, int row)
    {
        String firstElement = array[row][0];
        for (int col = 0; col < array[0].length - 1; col++)
        {
            array[row][col] = array[row][col + 1];
        }
        array[row][array[0].length - 1] = firstElement;
    }

    //shift a row to the right
    public static void shiftRowRight(String[][] array, int row)
    {
        String lastElement = array[row][array[0].length - 1];
        for (int col = array[0].length - 1; col > 0; col--)
        {
            array[row][col] = array[row][col - 1];
        }
        array[row][0] = lastElement;
    }

    //shift a column up
    public static void shiftColumnUp(String[][] array, int col)
    {
        String firstElement = array[0][col];
        for (int row = 0; row < array.length - 1; row++)
        {
            array[row][col] = array[row + 1][col];
        }
        array[array.length - 1][col] = firstElement;
    }

    //shift a column down
    public static void shiftColumnDown(String[][] array, int col)
    {
        String lastElement = array[array.length - 1][col];
        for (int row = array.length - 1; row > 0; row--)
        {
            array[row][col] = array[row - 1][col];
        }
        array[0][col] = lastElement;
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
        String [][] trees = {
                {"Pine", "Oak", "Maple"},
                {"Birch", "Palm", "Willow"},
                {"Cedar", "Spruce", "Redwood"}
            };

        //output
        printOutput(trees);
        System.out.println();

        shiftRowLeft(trees, 1);
        printOutput(trees);
        System.out.println();

        shiftRowRight(trees, 2);
        printOutput(trees);
        System.out.println();

        shiftColumnUp(trees, 1);
        printOutput(trees);
        System.out.println();

        shiftColumnDown(trees, 0);
        printOutput(trees);
        System.out.println();

    }
}
