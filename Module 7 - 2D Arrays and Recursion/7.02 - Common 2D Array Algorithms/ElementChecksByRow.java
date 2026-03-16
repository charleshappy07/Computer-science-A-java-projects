/**
 * Element property checks within a specified row (at least one, all, count).
 *
 * @author APCS Team
 * @version 2025
 */
public class ElementChecksByRow
{

    //checks if a defined value matches a value within a specified row
    public static boolean checkOneRow(String [][] table, int row, String check)
    {
        boolean result = false;
        for(int i = 0; i < table[0].length; i++)
        {
            if(table[row][i].equals(check))
            {
                result = true;
            }
        }
        return result;
    }

    //checks if a defined value matches all the values in a specified row
    public static boolean checkAllRow(String [][] table, int row, String check)
    {
        boolean result = false;
        int count = 0;
        for(int i = 0; i < table[0].length; i++)
        {
            if(table[row][i].equals(check))
            {
                count++;
            }
        }
        if(count == table[0].length)
        {
            result = true;
        }
        return result;
    }

    //counts the number of times a defined value matches the values in a specified row
    public static int countMatchRow(String [][] table, int row, String check)
    {
        int count = 0;
        for(int i = 0; i < table[0].length; i++)
        {
            if(table[row][i].equals(check))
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

        int row = 0;
        String checkDog = "Labradoodle";

        //output
        printOutput(dogs);
        System.out.println();
        System.out.println("Checking for " + checkDog + " in row " + row + ": " + checkOneRow(dogs, row, checkDog));
        System.out.println("Checking for " + checkDog + " in all of row " + row + ": " + checkAllRow(dogs, row, checkDog));
        System.out.println("Counting matches for " + checkDog + " in row " + row + ": " + countMatchRow(dogs, row, checkDog));
    }
}
