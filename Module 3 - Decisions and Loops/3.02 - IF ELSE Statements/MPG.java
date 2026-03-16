/**
 * This program calculates a vehicle's fuel efficiency based on 
 * miles per gallon (mpg) and categorizes the efficiency.
 *
 * @author Charles Goncharov-Pitts
 * @date November 17, 2025
 * @version 2025
 */

import java.util.Scanner;

public class MPG
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        
        String tripName = "";
        double milesDriven = 0.0;
        double gallonsUsed = 0.0;
        int vehicleType = 0;
        double mpg = 0.0;
        String category = "";
        String vehicleTypeName = "";
        
        System.out.print("Enter a name for the trip: ");
        tripName = in.nextLine();
        
        System.out.print("Enter the miles driven on the trip: ");
        milesDriven = in.nextDouble();
        
        System.out.print("Enter the gallons used on the trip: ");
        gallonsUsed = in.nextDouble();
        
        System.out.print("Enter the type of car: 0 for traditional, 1 for hybrid, 2 for electric): ");
        vehicleType = in.nextInt();
        
        if (vehicleType == 2)
        {
            mpg = 0.0;
        }
        else
        {
            mpg = milesDriven / gallonsUsed;
        }
        
        if (vehicleType == 0)
        {
            vehicleTypeName = "Traditional";
        }
        else if (vehicleType == 1)
        {
            vehicleTypeName = "Hybrid";
        }
        else if (vehicleType == 2)
        {
            vehicleTypeName = "Electric";
        }
        
        if (vehicleType == 2)
        {
            category = "Electric Efficiency";
        }
        else if (mpg < 15)
        {
            category = "Poor";
        }
        else if (mpg < 21)
        {
            category = "Fair";
        }
        else if (mpg < 31)
        {
            category = "Average";
        }
        else if (mpg < 41)
        {
            category = "Good";
            
            if (vehicleType == 1)
            {
                category = "Hybrid Efficiency";
            }
        }
        else
        {
            category = "Excellent";
        }
        
        mpg = (int)(mpg * 10.0 + 0.5) / 10.0;
        
        System.out.println();
        System.out.println("\t\tTrip Summary");
        System.out.println("******************************************");
        System.out.println("Trip Name: " + tripName);
        System.out.println("Vehicle Type: " + vehicleTypeName);
        System.out.println("Miles Driven: " + milesDriven);
        System.out.println("Gallons of gas used: " + gallonsUsed);
        System.out.println("Trip MPG: " + mpg);
        System.out.println("Your trip's fuel efficiency: " + category);
        
    }//end main
}//end class

