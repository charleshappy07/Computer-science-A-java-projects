/**
 * AvatarTester class - tests the Avatar class
 * 
 * @author Charles Goncharov-Pitts
 * @date December 14, 2025
 * @purpose Client class to test the Avatar program
 */

import java.util.Scanner;

public class AvatarTester
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        
        
        System.out.print("Enter the name of your avatar: ");
        String avatarName = in.nextLine();
        
        
        Avatar player = new Avatar(avatarName, 0);
        
        
        for (int i = 1; i <= 3; i++)
        {
            System.out.print("Enter the level for game " + i + ": ");
            int gameLevel = in.nextInt();
            
            
            player.updateLevel(gameLevel);
        }
        
       
        System.out.println("\nAvatar Name: " + player.getName());
        System.out.println("Current Level: " + player.getLevel());
    }
}
