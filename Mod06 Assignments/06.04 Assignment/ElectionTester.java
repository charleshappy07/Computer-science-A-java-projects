/**
 * Purpose: This class demonstrates traversal algorithms to evaluate
 * the results of a mock election with an ArrayList.
 *
 * @author Charles Goncharov-Pitts
 * @version 2025
 */
import java.util.*;

public class ElectionTester
{
    public static void main(String[] args)
    {
        // Create ArrayList containing five Candidate objects
        ArrayList<Candidate> election = new ArrayList<Candidate>();
        
        election.add(new Candidate("Casey Rivera", 6000));
        election.add(new Candidate("Taylor Davis", 2400));
        election.add(new Candidate("James Nguyen", 1800));
        election.add(new Candidate("Sophia Lopez", 2500));
        election.add(new Candidate("Liam Johnson", 1800));
        
        // Print raw election data
        System.out.println("Raw Election Data:");
        System.out.println();
        printResults(election);
        System.out.println();
        System.out.println();
        
        // Print election results table with percentages
        System.out.println("Election Results:");
        System.out.println();
        printTable(election);
        System.out.println();
        
        // Print total number of votes
        int totalVotes = totalVotes(election);
        System.out.println("Total number of votes in election: " + totalVotes);
    }
    
    /**
     * Traverses through the ArrayList and prints out each element
     * @param candidates - the ArrayList of Candidate objects
     */
    public static void printResults(ArrayList<Candidate> candidates)
    {
        for(Candidate c : candidates)
        {
            System.out.println(c);
        }
    }
    
    /**
     * Traverses through the ArrayList and counts the total of the votes
     * for all the candidates. Returns that number.
     * @param candidates - the ArrayList of Candidate objects
     * @return the total number of votes for all candidates
     */
    public static int totalVotes(ArrayList<Candidate> candidates)
    {
        int total = 0;
        for(Candidate c : candidates)
        {
            total += c.getVotes();
        }
        return total;
    }
    
    /**
     * Traverses through the ArrayList and creates a table with columns
     * for the Candidate name, followed by votes received, and then the
     * percentage of total votes
     * @param candidates - the ArrayList of Candidate objects
     */
    public static void printTable(ArrayList<Candidate> candidates)
    {
        // Print table header
        System.out.printf("%-20s%15s%15s\n", "Candidate", "Votes", "% of Total");
        System.out.printf("%-20s%15s%15s\n", "", "Received", "Votes");
        System.out.println("-----------------------------------------------------");
        
        // Calculate total votes for percentage calculations
        int total = totalVotes(candidates);
        
        // Print each candidate's data
        for(Candidate c : candidates)
        {
            String name = c.getName();
            int votes = c.getVotes();
            double percentage = (votes * 100.0) / total;
            
            System.out.printf("%-20s%15d%15.2f\n", name, votes, percentage);
        }
    }
}
