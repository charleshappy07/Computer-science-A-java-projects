/**
 * Planet Gravity Program
 * This program calculates the surface gravity of a planet in our solar system.
 * 
 * @author Charles Goncharov-Pitts
 * @version 2025
 */

public class PlanetGravity
{
    public static double calcSurfaceGravity(double mass, double radius)
    {
        double G = 6.67e-11;
        return (G * mass) / Math.pow(radius, 2);
    }
    
    public static void displayHeader()
    {
        System.out.println("\t\t\tPlanetary Data");
        System.out.println("Planet\t\tDiameter (km)\t\tMass (kg)\t\tg (m/s^2)");
        System.out.println("-------------------------------------------------------------------------------");
    }
    
    public static void displayPlanetData(String name, double diameter, double mass, double gravity)
    {
        System.out.println(name + "\t\t" + diameter + "\t\t\t" + mass + "\t\t" + gravity);
    }
    
    public static void main(String[] args)
    {
        String planetName = "Mars";
        double diameter = 6794.0;
        double mass = 6.4219e23;
        
        double radius = (diameter / 2) * 1000;
        
        double gravity = calcSurfaceGravity(mass, radius);
        
        displayHeader();
        displayPlanetData(planetName, diameter, mass, gravity);
    }
}
