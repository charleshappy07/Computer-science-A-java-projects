    /**
     * Carnival Ticket Program
     * This program determines ticket cost and generates user ID for carnival guests.
     * 
     * @author Charles Goncharov-Pitts
     * @date December 3, 2025
     * @version 2025
     */

    import java.util.Scanner;

    public class CarnivalTicket
    {
        public static void printTicket(String name, String id, double price)
        {
            System.out.println("Welcome to the Fun Time Carnival, " + name + "!");
            System.out.println("Your user ID is " + id);
            System.out.println("The cost of your ticket is $" + (int)price);
            System.out.println("Have a fun time at the carnival today!");
        }
        
        public static void main(String[] args)
        {
            Scanner in = new Scanner(System.in);
            String continueResponse = "yes";
            
            while(continueResponse.equals("yes"))
            {
                System.out.print("Enter your first and last name: ");
                String fullName = in.nextLine();
                
                int spaceIndex = fullName.indexOf(" ");
                String firstInitial = fullName.substring(0, 1);
                String lastName = fullName.substring(spaceIndex + 1);
                
                System.out.print("Enter your age: ");
                int age = in.nextInt();
                in.nextLine();
                
                System.out.print("Are you a first responder? (yes/no): ");
                String firstResponder = in.nextLine();
                
                System.out.print("Are you a veteran? (yes/no): ");
                String veteran = in.nextLine();
                
                double ticketPrice = 0.0;
                
                if(age < 3)
                {
                    ticketPrice = 2.0;
                }
                else if(age <= 5)
                {
                    ticketPrice = 9.0;
                }
                else if(age <= 18)
                {
                    ticketPrice = 11.0;
                }
                else
                {
                    ticketPrice = 12.0;
                }
                
                if(age > 18)
                {
                    if(firstResponder.equals("yes"))
                    {
                        ticketPrice = ticketPrice * 0.5;
                    }
                    else if(veteran.equals("yes"))
                    {
                        ticketPrice = ticketPrice * 0.5;
                    }
                }
                
                int randomNum = (int)(Math.random() * 1000) + 1;
                String userID = firstInitial + lastName + randomNum;
                
                System.out.println();
                printTicket(fullName, userID, ticketPrice);
                
                System.out.println();
                System.out.print("Would you like to purchase another ticket? (yes/no): ");
                continueResponse = in.nextLine();
                System.out.println();
            }
            
            System.out.println("Thank you for visiting the Fun Time Carnival!");
        }
    }
