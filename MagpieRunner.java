/**
 * MagpieRunner - Client class that runs the Magpie chatbot
 * 
 * @author Charles Goncharov-Pitts
 * @date December 14, 2025
 * @purpose Creates and runs the Magpie chatbot, handling user input/output
 */

import java.util.Scanner;

public class MagpieRunner
{
    public static void main(String[] args)
    {
        Magpie maggie = new Magpie();
        
        System.out.println(maggie.getGreeting());
        Scanner in = new Scanner(System.in);
        String statement = in.nextLine();
        
        while (!statement.equals("Bye"))
        {
            System.out.println(maggie.getResponse(statement));
            statement = in.nextLine();
        }
        
        System.out.println("Thanks for chatting with me! Goodbye!");
    }
}
