/**
 * Element property checks within a specified column (at least one, all, count).
 *
 * @author APCS Team
 * @version 2025
 */
public class ElementChecksByColumn
{
    //checks if a defined value matches a value within a specified column
    public static boolean checkOneColumn(String [][] table, int col, String check)
    {
        boolean result = false;
        for(int i = 0; i < table.length; i++)
        {
            if(table[i][col].equals(check))
            {
                result = true;
            }
        }
        return result;
    }

    //checks if a defined value matches all the values in a specified column
    public static boolean checkAllColumn(String [][] table, int col, String check)
    {
        boolean result = false;
        int count = 0;
        for(int i = 0; i < table.length; i++)
        {
            if(table[i][col].equals(check))
            {
                count++;
            }
        }
        if(count == table.length)
        {
            result = true;
        }
        return result;
    }

    //counts the number of times a defined value matches the values in a specified column
    public static int countMatchColumn(String [][] table, int col, String check)
    {
        int count = 0;
        for(int i = 0; i < table.length; i++)
        {
            if(table[i][col].equals(check))
            {
                count++;
            }
        }
        return count;
    }

    //outputs the 2D array
    public static void printOutput(String [][] table)
    {
        for(String [] tab : table)
        {
            for(String t : tab)
            {
                System.out.printf("%-20s", t);
            }
            System.out.println();
        }
    }

    public static void main(String [] args)
    {
        //2D Array
        String [][] dogs = {
                {"German Shepherd", "Labradoodle", "Labrador Retriever"},
                {"Bulldog", "Labradoodle", "Australian Shepherd"},
                {"Labradoodle", "Labradoodle", "Labradoodle"}
            };

        int col = 0;
        String checkDog = "Labradoodle";

        //output
        printOutput(dogs);
        System.out.println();
        System.out.println("Checking for " + checkDog + " in column " + col + ": " + checkOneColumn(dogs, col, checkDog));
        System.out.println("Checking for " + checkDog + " in all of column " + col + ": " + checkAllColumn(dogs, col, checkDog));
        System.out.println("Counting matches for " + checkDog + " in column " + col + ": " + countMatchColumn(dogs, col, checkDog));
    }
}
