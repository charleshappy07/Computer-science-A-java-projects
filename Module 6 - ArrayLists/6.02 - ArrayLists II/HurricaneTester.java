/**
 * Tester program to calculate average category, pressure, and wind speed
 * of Atlantic hurricanes within a given year range using ArrayLists.
 * 
 * @author Charles Goncharov-Pitts
 * @version 2026
 */
 
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;

public class HurricaneTester
{
    public static void main(String[] args) throws IOException
    {
        //read data from text file & put in an array
        File fileName = new File("hurricanedata.txt");
        Scanner inFile = new Scanner(fileName);
        int numValues = 0;
        
        //count number of lines in text file
        while (inFile.hasNextLine() )
        {
            inFile.nextLine();
            numValues++;
        }
        inFile.close();
        
        
        //initialize arrays based on lines counted in text file
        int [] years = new int[numValues];
        String [] months = new String[numValues];
        int [] pressures = new int[numValues];
        double [] windSpeeds = new double[numValues];
        String [] names = new String[numValues];
        
        //read and assign data from text file to the arrays
        inFile = new Scanner(fileName);
        int index = 0;
        while(inFile.hasNext() )
        {
            years[index] = inFile.nextInt();
            months[index] = inFile.next();
            pressures[index] = inFile.nextInt();
            windSpeeds[index] = inFile.nextDouble();
            names[index] = inFile.next();
            index++;
        }
        inFile.close();
        
        //create an array to store the categories for each hurricane
        int[] categories = new int[numValues];
        
        //convert the values in the windspeed array to MPH, use the converted windspeeds to fill the categories array
        for(int i = 0; i < numValues; i++)
        {
            // Convert knots to mph (1 knot = 1.15078 mph)
            windSpeeds[i] = windSpeeds[i] * 1.15078;
            
            // Categorize using Saffir-Simpson scale
            if(windSpeeds[i] >= 157)
            {
                categories[i] = 5;
            }
            else if(windSpeeds[i] >= 130)
            {
                categories[i] = 4;
            }
            else if(windSpeeds[i] >= 111)
            {
                categories[i] = 3;
            }
            else if(windSpeeds[i] >= 96)
            {
                categories[i] = 2;
            }
            else if(windSpeeds[i] >= 74)
            {
                categories[i] = 1;
            }
            else
            {
                categories[i] = 0;
            }
        }
        
        //user prompted for range of years
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a starting year within the range: ");
        int startYear = input.nextInt();
        System.out.print("Please enter an ending year within the range: ");
        int endYear = input.nextInt();
        
        //create a Hurricane ArrayList of hurricane objects that are in the user's requested range
        ArrayList<Hurricane> hurricanes = new ArrayList<Hurricane>();
        
        for(int i = 0; i < numValues; i++)
        {
            if(years[i] >= startYear && years[i] <= endYear)
            {
                hurricanes.add(new Hurricane(years[i], names[i], months[i], categories[i], pressures[i], windSpeeds[i]));
            }
        }
        
        //print the hurricanes in the user's requested range
        System.out.println("\n                Hurricanes " + startYear + " - " + endYear);
        System.out.println();
        System.out.printf("%-6s %-15s %-10s %-17s %-15s%n", "Year", "Hurricane", "Category", "Pressure (mb)", "Wind Speed (mph)");
        System.out.println("======================================================================================");
        
        for(Hurricane h : hurricanes)
        {
            System.out.println(h);
        }
        
        //calculate and display the summary data using the ArrayList
        // Initialize variables for calculations
        double sumCategory = 0.0;
        double sumPressure = 0.0;
        double sumWindspeed = 0.0;
        int minCategory = Integer.MAX_VALUE;
        int maxCategory = Integer.MIN_VALUE;
        int minPressure = Integer.MAX_VALUE;
        int maxPressure = Integer.MIN_VALUE;
        double minWindspeed = Double.MAX_VALUE;
        double maxWindspeed = Double.MIN_VALUE;
        
        // Arrays to count categories 1-5
        int[] catCount = new int[6]; // index 0-5 for categories 0-5
        
        // Calculate sums and find min/max
        for(Hurricane h : hurricanes)
        {
            int cat = h.getCat();
            int pressure = h.getPressure();
            double windspeed = h.getWindspeed();
            
            sumCategory += cat;
            sumPressure += pressure;
            sumWindspeed += windspeed;
            
            if(cat < minCategory) minCategory = cat;
            if(cat > maxCategory) maxCategory = cat;
            if(pressure < minPressure) minPressure = pressure;
            if(pressure > maxPressure) maxPressure = pressure;
            if(windspeed < minWindspeed) minWindspeed = windspeed;
            if(windspeed > maxWindspeed) maxWindspeed = windspeed;
            
            catCount[cat]++;
        }
        
        // Calculate averages
        int totalHurricanes = hurricanes.size();
        double avgCategory = sumCategory / totalHurricanes;
        double avgPressure = sumPressure / totalHurricanes;
        double avgWindspeed = sumWindspeed / totalHurricanes;
        
        // Display summary statistics
        System.out.println();
        System.out.printf("%-20s %-6.1f%n", "Average:", avgCategory);
        System.out.printf("%-20s %-6d%n", "Minimum:", minCategory);
        System.out.printf("%-20s %-6d%n", "Maximum:", maxCategory);
        
        System.out.printf("\n%-20s %-6.1f%n", "", avgPressure);
        System.out.printf("%-20s %-6d%n", "", minPressure);
        System.out.printf("%-20s %-6d%n", "", maxPressure);
        
        System.out.printf("\n%-20s %-6.2f%n", "", avgWindspeed);
        System.out.printf("%-20s %-6.2f%n", "", minWindspeed);
        System.out.printf("%-20s %-6.2f%n", "", maxWindspeed);
        
        System.out.println("\nSummary of Categories");
        for(int i = 1; i <= 5; i++)
        {
            System.out.println("Cat " + i + ": " + catCount[i]);
        }
        
        input.close();
    }
}
