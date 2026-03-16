/**
 * City Weather object class
 * 
 * @author Charles Goncharov-Pitts
 * @version 2025
 */

public class CityWeather
{
    // private instance variables - three arrays
    private String[] months;
    private double[] temperature;
    private double[] precipitation;

    // constructor with parameters
    public CityWeather(String[] months, double[] temperature, double[] precipitation)
    {
        this.months = months;
        this.temperature = temperature;
        this.precipitation = precipitation;
    }

    // setters and getters for each private instance variable
    public void setMonths(String[] months)
    {
        this.months = months;
    }
    
    public String[] getMonths()
    {
        return months;
    }
    
    public void setTemperature(double[] temperature)
    {
        this.temperature = temperature;
    }
    
    public double[] getTemperature()
    {
        return temperature;
    }
    
    public void setPrecipitation(double[] precipitation)
    {
        this.precipitation = precipitation;
    }
    
    public double[] getPrecipitation()
    {
        return precipitation;
    }

    // method to calculate the average of temperature
    public double calcAverageTemperature()
    {
        double sum = 0.0;
        for(int i = 0; i < temperature.length; i++)
        {
            sum += temperature[i];
        }
        return sum / temperature.length;
    }
      
    // method to calculate total precipitation array
    public double calcTotalPrecipitation()
    {
        double total = 0.0;
        for(int i = 0; i < precipitation.length; i++)
        {
            total += precipitation[i];
        }
        return total;
    }
        
    // method to calculate temperature in Celsius (current index of temperature array passed as a parameter) 
    public double convertToCelsius(int index)
    {
        // Formula: C = (F - 32) * 5/9
        return (temperature[index] - 32) * 5.0 / 9.0;
    }
    
    // method to calculate precipitation in centimeters (current index of precipitation array passed as a parameter) 
    public double convertToCentimeters(int index)
    {
        // Formula: 1 inch = 2.54 centimeters
        return precipitation[index] * 2.54;
    }
}
