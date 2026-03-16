import java.util.ArrayList;

public class Tournament {
    ArrayList<Avatar> eTeam;
    
    public Tournament(ArrayList teamMembers) {
        eTeam = teamMembers;
    }
    
    public String topThree(ArrayList<Avatar> eTeam) {
        // Step 1: Validate that there are at least 3 players
        if (eTeam.size() < 3) {
            return "The top 3 players representing us in this year's tournament:\nNot enough players.";
        }
        
        // Step 2: Initialize index variables for top 3 players
        int first = 0;
        int second = 1;
        int third = 2;
        
        // Step 3: Sort the first three players to establish initial rankings
        // Compare second with first
        if (eTeam.get(second).getLevel() > eTeam.get(first).getLevel()) {
            int temp = first;
            first = second;
            second = temp;
        }
        
        // Compare third with first and second
        if (eTeam.get(third).getLevel() > eTeam.get(first).getLevel()) {
            int temp = first;
            first = third;
            third = second;
            second = temp;
        } else if (eTeam.get(third).getLevel() > eTeam.get(second).getLevel()) {
            int temp = second;
            second = third;
            third = temp;
        }
        
        // Step 4: Iterate through remaining players (starting at index 3)
        for (int i = 3; i < eTeam.size(); i++) {
            int currentLevel = eTeam.get(i).getLevel();
            
            // Compare current player's level with top 3 and shift as needed
            if (currentLevel > eTeam.get(first).getLevel()) {
                // Current is higher than first: shift first→second, second→third
                third = second;
                second = first;
                first = i;
            } else if (currentLevel > eTeam.get(second).getLevel()) {
                // Current is higher than second: shift second→third
                third = second;
                second = i;
            } else if (currentLevel > eTeam.get(third).getLevel()) {
                // Current is higher than third: replace third
                third = i;
            }
        }
        
        // Step 5: Build and return the formatted result string
        return "The top 3 players representing us in this year's tournament:\n" +
               eTeam.get(first) + " ** " + eTeam.get(second) + " ** " + eTeam.get(third);
    }
}
