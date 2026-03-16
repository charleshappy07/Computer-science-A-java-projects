/**
 * PetServicesTester - Client class for the Common 2D Array Algorithms Project.
 * Purpose: Initialize branch names, service names, and ratings; create PetServices
 * and run calculateAverages() and displayRatings() to output results.
 *
 * @author [Your Name]
 * @date [Date]
 * @version 2025
 */
public class PetServicesTester
{
    public static void main(String[] args)
    {
        String[] services = {"Boarding", "Training", "Daycare", "Veterinary Care", "Pet Sitting"};
        String[] branches = {"Orlando", "Tampa", "Atlanta", "Boston", "Chicago", "Los Angeles"};

        int[][] ratings = {
            {4, 5, 3, 4, 5, 4},   // Boarding
            {2, 5, 5, 4, 3, 3},   // Training
            {3, 5, 5, 2, 5, 5},   // Daycare
            {3, 3, 3, 5, 3, 5},   // Veterinary Care
            {4, 5, 4, 5, 5, 3}    // Pet Sitting
        };

        PetServices company = new PetServices(services, branches, ratings);
        company.calculateAverages();
        company.displayRatings();
    }
}
