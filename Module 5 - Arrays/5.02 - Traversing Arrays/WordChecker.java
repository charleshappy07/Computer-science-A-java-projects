/**
 * WordChecker class that validates and analyzes an array of String words.
 * This class can check if a target word exists in the array, verify if the
 * array contains the expected number of words, and count total characters.
 * 
 * @author Charles Goncharov-Pitts
 * @date January 21, 2026
 * @version 2026
 */

public class WordChecker
{
    // Instance variable myWords contains an array of String values storing the words
    // from the phrase - where each element is a single word.
    private String[] myWords;
    
    // Instance variable myNumWords is a count validation to confirm the number of
    // words found in the phrase.
    private int myNumWords;
    
    // Instance variable myTargetWord contains a target word to be located in the array
    private String myTargetWord;
    
    /**
     * Constructor that initializes the WordChecker with an array of words,
     * the expected number of words, and a target word to search for.
     * 
     * @param words - array of String values representing words from a phrase
     * @param numWords - expected number of words in the phrase
     * @param targetWord - word to search for in the array
     */
    public WordChecker(String[] words, int numWords, String targetWord)
    {
        myWords = words;
        myNumWords = numWords;
        myTargetWord = targetWord;
    }
    
    /**
     * Checks if the target word (myTargetWord) exists in the words array.
     * 
     * @return true if myTargetWord is found in myWords array, false otherwise
     */
    public boolean isWithin()
    {
        // Traverse through each word in the array
        for (int i = 0; i < myWords.length; i++)
        {
            // Check if current word equals the target word
            if (myWords[i].equals(myTargetWord))
            {
                return true;  // Found the target word
            }
        }
        
        // Target word not found after checking all elements
        return false;
    }
    
    /**
     * Checks if the number of words in the array matches the expected count.
     * 
     * @return true if myWords array length equals myNumWords, false otherwise
     */
    public boolean sameNumber()
    {
        // Compare array length with the expected number of words
        if (myWords.length == myNumWords)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    
    /**
     * Calculates the total number of characters across all words in the array.
     * 
     * @return total count of characters in all strings in myWords array
     */
    public int totalChar()
    {
        // Initialize accumulator variable to 0
        int total = 0;
        
        // Traverse through each word in the array
        for (int i = 0; i < myWords.length; i++)
        {
            // Add the length of current word to total
            total += myWords[i].length();
        }
        
        // Return the accumulated total
        return total;
    }
}
