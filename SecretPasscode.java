/**
 * Randomly generate passwords.
 *
 * @author APCS Team
 * @version2025
 * 
 */
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;
import java.util.Scanner;

public class SecretPasscode
{
    public static void main(String [] args) throws IOException
    {
        String userChoice = "Y";
        int pwLength = 0;
        int randNum = 0; 
        String password = "";

        // initialize scanner and print writer
        Scanner in = new Scanner(System.in);
        PrintWriter outFile = new PrintWriter(new File("passwords.txt"));

        System.out.println("**********************************************************");
        System.out.println("Welcome to a simple password generator. \nThe password will include lowercase, uppercase, & numbers.");
        
        // the user wants to continue
        while(userChoice.equalsIgnoreCase("Y"))
        {
            // ask for password length 
            System.out.print("Enter a password Length (6 or more): ");
            pwLength = in.nextInt();
            
            // validate password length
            while(pwLength < 6)
            {
                System.out.println("  Password Length too short. Please try again.");
                System.out.print("Enter a password Length (6 or more): ");
                pwLength = in.nextInt();
            }
            
            // reset password for new generation
            password = "";
            
            // generate password
            for(int i = 0; i < pwLength; i++)
            {
                // generate a random character in the correct character set
                // randomly choose between numbers (0), uppercase (1), or lowercase (2)
                int charType = (int)(Math.random() * 3);
                
                if(charType == 0)
                {
                    // numbers: Unicode 48-57 (0-9)
                    randNum = (int)(Math.random() * 10) + 48;
                }
                else if(charType == 1)
                {
                    // uppercase: Unicode 65-90 (A-Z)
                    randNum = (int)(Math.random() * 26) + 65;
                }
                else
                {
                    // lowercase: Unicode 97-122 (a-z)
                    randNum = (int)(Math.random() * 26) + 97;
                }
                
                // concatenate the character to the password
                password += (char)randNum;
            }
            
            // write the password to the file
            outFile.println(password);
            
            System.out.println("\nA password has been written to the text file");
            System.out.print("Would you like to generate another password?  Y/N ");
            userChoice = in.next();
        }
        
        // when the user is done, close the text file so that it can be re-opened and read
        outFile.close();
        
        System.out.println("\nThank you for using the Pass Code Generator.");
        
        // read passwords back from text file and display to the screen
        File inFile = new File("passwords.txt");
        Scanner readFile = new Scanner(inFile);
        
        System.out.println("\nHere are your randomly generated codes:");
        int count = 1;
        while(readFile.hasNext())
        {
            String pass = readFile.nextLine();
            System.out.println(" " + count + ".\t" + pass);
            count++;
        }
        
        readFile.close();

    }//end main
}//end class

