/**
 * StringExplorer - Demonstrates String methods for the Magpie Chatbot Lab
 * 
 * @author Charles Goncharov-Pitts
 * @date December 14, 2025
 * @purpose  String methods: indexOf, substring, toLowerCase, toUpperCase
 */

public class StringExplorer
{
    public static void main(String[] args)
    {
        System.out.println("STRING METHODS DEMONSTRATION");
        System.out.println("============================\n");
        
        
        String sample = "The quick brown fox jumped over the lazy dog.";
        System.out.println("Sample String: \"" + sample + "\"\n");
        
        
        System.out.println("--- indexOf() Method ---");
        System.out.println("indexOf(\"quick\"): " + sample.indexOf("quick"));
        System.out.println("indexOf(\"slow\"): " + sample.indexOf("slow"));
        System.out.println("indexOf(\"o\"): " + sample.indexOf("o"));
        System.out.println("indexOf(\"o\", 13): " + sample.indexOf("o", 13));
        System.out.println();
        
        
        System.out.println("--- substring() Method ---");
        String word1 = "hamburger";
        System.out.println("\"hamburger\".substring(4, 8): " + word1.substring(4, 8));
        
        String word2 = "smiles";
        System.out.println("\"smiles\".substring(1, 5): " + word2.substring(1, 5));
        
        String word3 = "unhappy";
        System.out.println("\"unhappy\".substring(2): " + word3.substring(2));
        System.out.println();
        
        
        System.out.println("--- toLowerCase() Method ---");
        String upper = "PLEASE EXCUSE MY DEAR AUNT SALLY";
        System.out.println("Original: \"" + upper + "\"");
        System.out.println("toLowerCase(): \"" + upper.toLowerCase() + "\"");
        System.out.println();
        
        
        System.out.println("--- toUpperCase() Method ---");
        String lower = "please excuse my dear aunt sally";
        System.out.println("Original: \"" + lower + "\"");
        System.out.println("toUpperCase(): \"" + lower.toUpperCase() + "\"");
        System.out.println();
        
        
        System.out.println("--- length() Method ---");
        String msg = "Please Excuse My Dear Aunt Sally";
        System.out.println("\"" + msg + "\"");
        System.out.println("length(): " + msg.length());
        System.out.println();
        
        
        System.out.println("--- Combined Methods ---");
        System.out.println("\"" + msg + "\"");
        System.out.println("indexOf(\"e\"): " + msg.indexOf("e"));
        System.out.println("indexOf(\"dear\"): " + msg.indexOf("dear"));
        System.out.println("substring(17): \"" + msg.substring(17) + "\"");
        System.out.println("substring(17, 21): \"" + msg.substring(17, 21) + "\"");
        System.out.println();
        
        
        System.out.println("--- Chatbot-Relevant Examples ---");
        String statement = "I want to go to the park";
        int position = statement.indexOf("want");
        System.out.println("Statement: \"" + statement + "\"");
        System.out.println("indexOf(\"want\"): " + position);
        System.out.println("After \"want\": \"" + statement.substring(position + 4).trim() + "\"");
        System.out.println();
        
        String statement2 = "Would you like to go hiking with me?";
        System.out.println("Statement: \"" + statement2 + "\"");
        int pos1 = statement2.indexOf("Would you like to");
        int pos2 = statement2.indexOf("with me");
        System.out.println("indexOf(\"Would you like to\"): " + pos1);
        System.out.println("indexOf(\"with me\"): " + pos2);
    }
}
