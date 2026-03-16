/**
 * City Weather client class
 * 
 * @author Charles Goncharov-Pitts
 * @version 2025
 */
import java.util.Scanner;
public class CityWeatherTester
{
    // method to print results 
    public static void printWeatherData(String city, String state, String[] month, 
                                       double[] temperature, double[] precipitation,
                                       String tempLabel, String precipLabel,
                                       double average, double total)
    {
        //Output: display table of weather data including average and total
        System.out.println();
        System.out.println("           Weather Data");
        System.out.println("      Location: " + city + ", " + state);
        System.out.println("Month     Temperature (" + tempLabel + ")     Precipitation (" + precipLabel + ")");
        System.out.println();
        System.out.println("***************************************************");
        
        for(int index = 0; index < temperature.length; index++)
        {
            // use printf to format - String left-aligned, numbers right-aligned with 1 decimal
            System.out.printf("%-10s%10.2f%20.2f%n", month[index], temperature[index], precipitation[index]);
        }
        
        // Display average and total with 2 decimal places
        System.out.printf("%nAverage: %7.2f     Total: %.2f%n", average, total);
    }
    
    public static void main(String[] args)
    {
        //Declare and initialize variables
        Scanner in = new Scanner(System.in);  
        String city = "Miami";  //choose a city from the table provided
        String state = "Florida";  //choose a city from the table provided
  
        String[] month = {"Jan.", "Feb.", "Mar.", "Apr.", "May", "Jun.", 
                          "Jul.", "Aug.", "Sep.", "Oct.", "Nov.", "Dec."};     //complete initialization of months array
        double[] temperature = {68.1, 69.1, 72.4, 75.7, 79.6, 82.4, 
                               83.7, 83.6, 82.4, 78.8, 74.4, 69.9};     //complete initialization of temperatures array
        double[] precipitation = {1.9, 2.1, 2.6, 3.4, 5.5, 8.5, 
                                 5.8, 8.6, 8.4, 6.2, 3.4, 2.2};     //complete initialization of precipitation array
    
        String tempLabel = "F";    //initialize to F
        String precipLabel = "i"; //initialize to i
        
        //instantiate CityWeather object 
        CityWeather weather = new CityWeather(month, temperature, precipitation);
        
        //input to decide F/C and in/cm 
        System.out.print("Choose the temperature scale (F = Fahrenheit, C = Celsius): ");
        String tempChoice = in.next();
        
        System.out.print("Choose the precipitation scale (i = inches, c = centimeters): ");
        String precipChoice = in.next();
        
        //conditions & method call to convert temp, if needed 
        if(tempChoice.equalsIgnoreCase("C"))
        {
            // Convert all temperatures to Celsius
            for(int i = 0; i < temperature.length; i++)
            {
                temperature[i] = weather.convertToCelsius(i);
            }
            tempLabel = "C";
        }
        
        //conditions & method call to convert prec, if needed 
        if(precipChoice.equalsIgnoreCase("C"))
        {
            // Convert all precipitation to centimeters
            for(int i = 0; i < precipitation.length; i++)
            {
                precipitation[i] = weather.convertToCentimeters(i);
            }
            precipLabel = "c";
        }
        
        //method call to calculate the average temperature
        double averageTemp = weather.calcAverageTemperature();
        
        //method call to calculate the total precipitation
        double totalPrecip = weather.calcTotalPrecipitation();
                     
        //method call to print results 
        //(hint: Need parameters for month, temperature, precipitation arrays,
        //data labels and the average temperature, total precipitation variables)
        printWeatherData(city, state, month, temperature, precipitation, 
                        tempLabel, precipLabel, averageTemp, totalPrecip);

    }//end main
}//end class
