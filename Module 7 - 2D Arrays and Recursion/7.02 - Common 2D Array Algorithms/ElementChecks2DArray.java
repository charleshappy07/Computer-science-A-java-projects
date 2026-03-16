/**
 * Element property checks for the entire 2D array (at least one, all, count).
 *
 * @author APCS Team
 * @version 2025
 */
public class ElementChecks2DArray
{
    //checks if a defined value matches a value within a 2D array
    public static boolean checkOneArray(String [][] table, String check)
    {
        boolean result = false;
        for(int i = 0; i < table.length; i++)
        {
            for(int j = 0; j < table[0].length; j++)
            {
                if(table[i][j].equals(check))
                {
                    result = true;
                }
            }
        }
        return result;
    }

    //checks if a defined value matches all the values within a 2D array
    public static boolean checkAllArray(String [][] table, String check)
    {
        boolean result = false;
        int count = 0;
        for(int i = 0; i < table.length; i++)
        {
            for(int j = 0; j < table[0].length; j++)
            {
                if(table[i][j].equals(check))
                {
                    count++;
                }
            }
        }
        if(count == table.length)
        {
            result = true;
        }
        return result;
    }

    //counts the number of times a defined value matches the values within a 2D array
    public static int countMatchArray(String [][] table, String check)
    {
        int count = 0;
        for(int i = 0; i < table.length; i++)
        {
            for(int j = 0; j < table[0].length; j++)
            {
                if(table[i][j].equals(check))
                {
                    count++;
                }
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
        //2D array
        String [][] dogs = {
                {"German Shepherd", "Labradoodle", "Labrador Retriever"},
                {"Bulldog", "Labradoodle", "Australian Shepherd"},
                {"Labradoodle", "Labradoodle", "Labradoodle"}
            };

        String checkDog = "Labradoodle";

        //output
        printOutput(dogs);
        System.out.println();
        System.out.println("Checking for " + checkDog + " in the 2D array: " + checkOneArray(dogs, checkDog));
        System.out.println("Checking for " + checkDog + " in all of the 2D array: " + checkAllArray(dogs, checkDog));
        System.out.println("Counting matches for " + checkDog + " in the 2D array: " + countMatchArray(dogs, checkDog));
    }
}
