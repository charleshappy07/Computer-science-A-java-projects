
/**
 * This program performs a magic trick that takes a 3-digit number,
 * converts it to a 6-digit number, performs divisions, and returns
 * to the original 3-digit number.
 *
 * @author Charles Goncharov-Pitts
 * @date October 23, 2025
 * @version 2025
 */


import java.util.Scanner;


public class MagicShowDba
{
    //precondition: all integer values are positive numbers > 100, and Strings are not null
    public static void displayResults(String firstInitial, String lastName,
                                     int originalRand, int step1, int step2, int step3, int step4)
    {
        
        System.out.println("Welcome to the FLVS Magic Show, " + firstInitial + ". " + lastName + "!");
        
        
        System.out.println();
        
        
        System.out.println("Your random number is: " + originalRand);
        System.out.println("    The new number is: " + step1);
        System.out.println("    Divided by 7 is: " + step2);
        System.out.println("    Divided by 11 is: " + step3);
        System.out.println("    Divided by 13 is: " + step4);
        System.out.println("The result is back to: " + originalRand);
        System.out.println();
        System.out.println("Have a fun time at the ");
        System.out.println("Magic Show today!");
    }
    
    
    public static void main(String[] args)
    {
        
        Scanner in = new Scanner(System.in);
        
        
        System.out.println("Welcome to the Magic Show!");
        System.out.println("This program will show you a neat trick based on just a few questions!");
        System.out.println();
        
        
        System.out.print("Please enter your first and last name: ");
        String fullName = in.nextLine();
        
       
        String firstName = fullName.substring(0, fullName.indexOf(" "));
        String lastName = fullName.substring(fullName.indexOf(" ") + 1);
        String firstInitial = firstName.substring(0, 1);
        
       
        System.out.print("Enter the lower limit for a 3-digit number: ");
        String lowerStr = in.next();
        int lowerLimit = Integer.parseInt(lowerStr);
        
        
        System.out.print("Enter the upper limit for a 3-digit number: ");
        String upperStr = in.next();
        int upperLimit = Integer.parseInt(upperStr);
        
       
        int randomNumber = (int)(Math.random() * (upperLimit - lowerLimit + 1)) + lowerLimit;
        
        
        int sixDigitNumber = randomNumber * 1000 + randomNumber;
        
       
        int divideBy7 = sixDigitNumber / 7;
        int divideBy11 = divideBy7 / 11;
        int divideBy13 = divideBy11 / 13;
        
        
        displayResults(firstInitial, lastName, randomNumber, sixDigitNumber, 
                      divideBy7, divideBy11, divideBy13);
    }
}
