/**
 * PetServices - Manages customer satisfaction ratings for a pet services company.
 * Purpose: Use standard 2D array algorithms to store ratings, calculate average
 * ratings per branch and per service, and identify the highest-rated branch and service.
 *
 * @author [Your Name]
 * @date [Date]
 * @version 2025
 */
public class PetServices
{
    private String[] services;
    private String[] branches;
    private int[][] ratings;
    private double[] serviceAverages;
    private double[] branchAverages;

    /**
     * Constructs a PetServices object with the given services, branches, and ratings.
     * @param services array of pet service names
     * @param branches array of branch names
     * @param ratings 2D array: rows = services, columns = branches (rating 1-5 per cell)
     */
    public PetServices(String[] services, String[] branches, int[][] ratings)
    {
        this.services = services;
        this.branches = branches;
        this.ratings = ratings;
        this.serviceAverages = new double[services.length];
        this.branchAverages = new double[branches.length];
    }

    /**
     * Calculates the average rating for each service (row) and each branch (column)
     * and stores results in serviceAverages and branchAverages.
     */
    public void calculateAverages()
    {
        // Average per service (each row)
        for (int row = 0; row < ratings.length; row++)
        {
            int sum = 0;
            for (int col = 0; col < ratings[0].length; col++)
            {
                sum += ratings[row][col];
            }
            serviceAverages[row] = (double) sum / ratings[0].length;
        }

        // Average per branch (each column)
        for (int col = 0; col < ratings[0].length; col++)
        {
            int sum = 0;
            for (int row = 0; row < ratings.length; row++)
            {
                sum += ratings[row][col];
            }
            branchAverages[col] = (double) sum / ratings.length;
        }
    }

    /**
     * Displays the ratings table and all calculated averages and highest-rated results.
     */
    public void displayRatings()
    {
        System.out.println("Customer Satisfaction Ratings");
        System.out.println("================================================");

        // Print column headers (branches)
        System.out.printf("%-18s", "");
        for (String branch : branches)
        {
            System.out.printf("%-12s", branch);
        }
        System.out.println();

        // Print each row: service name and ratings
        for (int row = 0; row < ratings.length; row++)
        {
            System.out.printf("%-18s", services[row]);
            for (int col = 0; col < ratings[0].length; col++)
            {
                System.out.printf("%-12d", ratings[row][col]);
            }
            System.out.println();
        }
        System.out.println();

        // Rating Averages section
        System.out.println("Rating Averages");
        System.out.println("==========================");

        for (int i = 0; i < services.length; i++)
        {
            System.out.printf("%-18s%.1f%n", services[i] + ": ", serviceAverages[i]);
        }
        System.out.println();

        for (int i = 0; i < branches.length; i++)
        {
            System.out.printf("%-18s%.1f%n", branches[i] + ": ", branchAverages[i]);
        }
        System.out.println();

        System.out.println("Highest Rated Service: " + getHighestRatedService());
        System.out.println("Highest Rated Branch: " + getHighestRatedBranch());
    }

    /**
     * Returns the name of the service with the highest average rating.
     * @return name of highest-rated service
     */
    public String getHighestRatedService()
    {
        int maxIndex = 0;
        for (int i = 1; i < serviceAverages.length; i++)
        {
            if (serviceAverages[i] > serviceAverages[maxIndex])
            {
                maxIndex = i;
            }
        }
        return services[maxIndex];
    }

    /**
     * Returns the name of the branch with the highest average rating.
     * @return name of highest-rated branch
     */
    public String getHighestRatedBranch()
    {
        int maxIndex = 0;
        for (int i = 1; i < branchAverages.length; i++)
        {
            if (branchAverages[i] > branchAverages[maxIndex])
            {
                maxIndex = i;
            }
        }
        return branches[maxIndex];
    }
}
