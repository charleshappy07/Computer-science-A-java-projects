/**
 * Avatar class for video game player information
 * 
 * @author Charles Goncharov-Pitts
 * @date December 14, 2025
 * @purpose Stores avatar name and level for a video game player
 */

public class Avatar
{
    // Instance variables
    private String myName;
    private int myLevel;
    
    /**
     * Constructor for Avatar class
     * @param name the name of the avatar
     * @param level the starting level (must be >= 0)
     * pre-condition: level >= 0
     */
    public Avatar(String name, int level)
    {
        myName = name;
        myLevel = level;
    }
    
    /**
     * Getter method for avatar name
     * @return the name of the avatar
     */
    public String getName()
    {
        return myName;
    }
    
    /**
     * Getter method for avatar level
     * @return the current level of the avatar
     */
    public int getLevel()
    {
        return myLevel;
    }
    
    /**
     * Setter method for avatar name
     * @param name the new name for the avatar
     */
    public void setName(String name)
    {
        myName = name;
    }
    
    /**
     * Updates the avatar level by the given amount
     * @param levelChange the amount to change the level (can be positive or negative)
     * Level cannot go below zero
     */
    public void updateLevel(int levelChange)
    {
        myLevel = myLevel + levelChange;
        
        
        if (myLevel < 0)
        {
            myLevel = 0;
        }
    }
    
    /**
     * Returns a String representation of the Avatar
     * @return formatted string with avatar name and level
     */
    public String toString()
    {
        return myName + ": " + myLevel;
    }
}
