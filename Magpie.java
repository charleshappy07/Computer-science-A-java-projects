/**
 * Magpie Part 2 - Enhanced chatbot with arrays and advanced responses
 * 
 * @author Charles Goncharov-Pitts
 * @date January 13, 2026
 * @purpose Chatbot that uses arrays and string processing for conversation
 */

public class Magpie
{
    /**
     * Get a default greeting
     * @return a greeting
     */
    public String getGreeting()
    {
        return "Hello, let's talk!";
    }
    
    /**
     * Gives a response to a user statement
     * @param statement the user statement
     * @return a response based on the rules given
     */
    public String getResponse(String statement)
    {
        String response = "";
        statement = statement.trim();
        
        // Activity 4: Check for "I dislike" or "You dislike"
        if (findPhrase(statement, "i dislike", 0) >= 0)
        {
            response = transformIDislikeStatement(statement);
        }
        else if (findPhrase(statement, "you dislike", 0) >= 0)
        {
            response = transformYouDislikeStatement(statement);
        }
        // Activity 4: Custom school phrase - "homework"
        else if (findPhrase(statement, "homework", 0) >= 0)
        {
            response = transformHomeworkStatement(statement);
        }
        // Activity 5: Check for "high school"
        else if (findPhrase(statement, "high school", 0) >= 0)
        {
            response = transformHighSchoolStatement(statement);
        }
        // Activity 3: Transform "I want" statements
        else if (findPhrase(statement, "i want", 0) >= 0)
        {
            response = transformIWantStatement(statement);
        }
        // Activity 3: Transform "Would you like to" statements
        else if (findPhrase(statement, "would you like to", 0) >= 0)
        {
            response = transformWouldYouLikeStatement(statement);
        }
        // Use findPhrase to check for keywords as whole words
        else if (findPhrase(statement, "no", 0) >= 0)
        {
            response = "Why so negative?";
        }
        else if (findPhrase(statement, "mother", 0) >= 0
                || findPhrase(statement, "father", 0) >= 0
                || findPhrase(statement, "sister", 0) >= 0
                || findPhrase(statement, "brother", 0) >= 0)
        {
            response = "Tell me more about your family.";
        }
        // Activity 2: Check for math or science
        else if (findPhrase(statement, "math", 0) >= 0
                || findPhrase(statement, "science", 0) >= 0)
        {
            response = "Is that your favorite class?";
        }
        // Activity 2: Check for school name
        else if (findPhrase(statement, "packer high school", 0) >= 0
                || findPhrase(statement, "packer", 0) >= 0)
        {
            response = "Packer High School is the best school!";
        }
        // Activity 2: Custom keyword - video games
        else if (findPhrase(statement, "video game", 0) >= 0
                || findPhrase(statement, "gaming", 0) >= 0
                || findPhrase(statement, "game", 0) >= 0)
        {
            response = "I love video games too! What's your favorite?";
        }
        else
        {
            response = getRandomResponse();
        }
        
        return response;
    }
    
    /**
     * Search for one word in phrase. The search is not case
     * sensitive. This method will check that the given goal
     * is not a substring of a longer string (so, for
     * example, "I know" does not contain "no").
     *
     * @param statement the string to search
     * @param goal the string to search for
     * @param startPos the character of the string to begin the search at
     * @return the index of the first occurrence of goal in
     *         statement or -1 if it's not found
     */
    private int findPhrase(String statement, String goal, int startPos)
    {
        String phrase = statement.trim().toLowerCase();
        goal = goal.toLowerCase();
        
        // The only change to indexOf is that it will start at a given position
        int pos = phrase.indexOf(goal, startPos);
        
        // While goal is found in the phrase
        while (pos >= 0)
        {
            // Check for a space or punctuation before the goal
            if (pos > 0)
            {
                String before = phrase.substring(pos - 1, pos);
                if (before.compareTo("a") >= 0 && before.compareTo("z") <= 0)
                {
                    // It's a letter, so this is part of a word
                    // Keep looking
                    pos = phrase.indexOf(goal, pos + 1);
                    continue;
                }
            }
            
            // Check for a space or punctuation after the goal
            int endPos = pos + goal.length();
            if (endPos < phrase.length())
            {
                String after = phrase.substring(endPos, endPos + 1);
                if (after.compareTo("a") >= 0 && after.compareTo("z") <= 0)
                {
                    // It's a letter, so this is part of a word
                    // Keep looking
                    pos = phrase.indexOf(goal, pos + 1);
                    continue;
                }
            }
            
            // If we made it here, we've found the word!
            return pos;
        }
        
        return -1;
    }
    
    /**
     * Take a statement with "I want <something>" and transform it into
     * "I would like <something>, too!"
     * @param statement the user statement, assumed to contain "I want"
     * @return the transformed statement
     */
    private String transformIWantStatement(String statement)
    {
        // Find the position of "I want"
        int pos = findPhrase(statement, "i want", 0);
        
        // Get everything after "I want " (including the space)
        String restOfStatement = statement.substring(pos + 7).trim();
        
        // Remove punctuation from the end
        restOfStatement = removePunctuation(restOfStatement);
        
        // Build the response
        return "I would like " + restOfStatement + ", too!";
    }
    
    /**
     * Take a statement with "Would you like to <activity> with me?"
     * and transform it into "When would you like me to <activity> with you?"
     * @param statement the user statement, assumed to contain "Would you like to"
     * @return the transformed statement
     */
    private String transformWouldYouLikeStatement(String statement)
    {
        // Find the position of "Would you like to"
        int posStart = findPhrase(statement, "would you like to", 0);
        
        // Find the position of "with me"
        int posEnd = findPhrase(statement, "with me", 0);
        
        // Extract the activity between them
        String activity = statement.substring(posStart + 18, posEnd).trim();
        
        // Build the response
        return "When would you like me to " + activity + " with you?";
    }
    
    /**
     * ACTIVITY 4: Take a statement with "I dislike <something>" and transform it
     * @param statement the user statement, assumed to contain "I dislike"
     * @return the transformed statement
     */
    private String transformIDislikeStatement(String statement)
    {
        // Find the position of "I dislike"
        int pos = findPhrase(statement, "i dislike", 0);
        
        // Get everything after "I dislike " (including the space)
        String restOfStatement = statement.substring(pos + 10).trim();
        
        // Remove punctuation from the end
        restOfStatement = removePunctuation(restOfStatement);
        
        // Build the response
        return "You said 'I dislike " + restOfStatement + "'? What do you dislike about it?";
    }
    
    /**
     * ACTIVITY 4: Take a statement with "You dislike <something>" and transform it
     * @param statement the user statement, assumed to contain "You dislike"
     * @return the transformed statement
     */
    private String transformYouDislikeStatement(String statement)
    {
        // Find the position of "You dislike"
        int pos = findPhrase(statement, "you dislike", 0);
        
        // Get everything after "You dislike " (including the space)
        String restOfStatement = statement.substring(pos + 12).trim();
        
        // Remove punctuation from the end
        restOfStatement = removePunctuation(restOfStatement);
        
        // Build the response
        return "I don't dislike " + restOfStatement + "! Why do you think I do?";
    }
    
    /**
     * ACTIVITY 4: Custom method for common school phrase - "homework"
     * Takes a statement with "homework" and creates an appropriate response
     * @param statement the user statement, assumed to contain "homework"
     * @return the transformed statement
     */
    private String transformHomeworkStatement(String statement)
    {
        // Remove punctuation from the end
        String cleanStatement = removePunctuation(statement);
        
        // Check if statement mentions not doing homework or hating it
        if (findPhrase(cleanStatement, "don't", 0) >= 0 || 
            findPhrase(cleanStatement, "hate", 0) >= 0 ||
            findPhrase(cleanStatement, "too much", 0) >= 0)
        {
            return "I hear you about homework! It can be challenging. What subject is it for?";
        }
        else
        {
            return "Homework is important for learning! Do you need help with it?";
        }
    }
    
    /**
     * ACTIVITY 5: Transform "high school" statements by mentioning a random class
     * @param statement the user statement, assumed to contain "high school"
     * @return the transformed statement
     */
    private String transformHighSchoolStatement(String statement)
    {
        // Array of classes
        String classes = "Calculus,History,English,Art,Chemistry,Physics,Spanish,Biology";
        String[] classArray = classes.split(",");
        
        // Choose a random class
        int randomIndex = (int)(Math.random() * classArray.length);
        String randomClass = classArray[randomIndex];
        
        // Build the response
        return "That's a great school! Are you in " + randomClass + "?";
    }
    
    /**
     * Helper method to remove punctuation from the end of a string
     * @param str the string to process
     * @return the string without ending punctuation
     */
    private String removePunctuation(String str)
    {
        if (str.length() > 0)
        {
            String lastChar = str.substring(str.length() - 1);
            if (lastChar.equals(".") || lastChar.equals("!") || 
                lastChar.equals("?") || lastChar.equals(","))
            {
                return str.substring(0, str.length() - 1);
            }
        }
        return str;
    }
    
    /**
     * ACTIVITY 5: Pick a default response using an array (refactored from nested if)
     * @return a non-committal string
     */
    private String getRandomResponse()
    {
        // Array of random responses
        String[] responses = {
            "Interesting",
            "Okay",
            "I haven't heard that one before",
            "What else could you tell me about that?",
            "Where did you hear that?",
            "Please, go on."
        };
        
        // Choose one at random
        int randomIndex = (int)(Math.random() * responses.length);
        
        return responses[randomIndex];
    }
}
