/**
 * Finding consecutive pairs in a row, column, or entire 2D array.
 *
 * @author APCS Team
 * @version 2025
 */
public class Pairs
{
    public static void main(String [] args)
    {
        int [][] attendance =
            {
                {100, 400, 250, 250},
                {250, 400, 175, 100},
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

        //checks for consecutive pairs in a row
        for(int i = 0; i < attendance[0].length - 1; i++)
        {
            if(attendance[row][i] == attendance[row][i + 1])
                System.out.println("In row " + row +", the value "+ attendance[row][i] + " is a consecutive pair.");
        }

        //checks for consecutive pairs in column
        for(int i = 0; i < attendance.length - 1; i++)
        {
            if(attendance[i][col] == attendance[i + 1][col])
                System.out.println("In column " + col +", the value "+ attendance[i][col] + " is a consecutive pair.");
        }

        //checks for consecutive pairs in a 2D Array
        for (int i = 0; i < attendance.length - 1; i++)
        {
            for (int j = 0; j < attendance[0].length - 1; j++)
            {
                if (attendance[i][j] == attendance[i][j + 1])
                {
                    System.out.println("In the 2D Array, the value " + attendance[i][j] + " is a consecutive pair horizontally.");
                }
                if (attendance[i][j] == attendance[i + 1][j])
                {
                    System.out.println("In the 2D Array, the value " + attendance[i][j] + " is a consecutive pair vertically.");
                }
            }
        }
    }
}
