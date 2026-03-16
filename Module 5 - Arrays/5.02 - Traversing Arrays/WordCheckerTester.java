/**
 * WordCheckerTester - Tests the WordChecker class methods
 * This is for YOUR TESTING ONLY - DO NOT SUBMIT THIS FILE
 * 
 * @author Charles Goncharov-Pitts
 * @date January 21, 2026
 */

public class WordCheckerTester
{
    public static void main(String[] args)
    {
        // Test Case 1: "Coding in Java rocks"
        System.out.println("========== TEST CASE 1 ==========");
        String[] words1 = {"Coding", "in", "Java", "rocks"};
        WordChecker checker1 = new WordChecker(words1, 4, "Java");
        
        System.out.println("Words: Coding, in, Java, rocks");
        System.out.println("Expected count: 4");
        System.out.println("Target word: Java");
        System.out.println();
        
        System.out.println("isWithin(): " + checker1.isWithin());
        System.out.println("Expected: true");
        System.out.println();
        
        System.out.println("sameNumber(): " + checker1.sameNumber());
        System.out.println("Expected: true");
        System.out.println();
        
        System.out.println("totalChar(): " + checker1.totalChar());
        System.out.println("Expected: 17 (6+2+4+5)");
        System.out.println();
        
        
        // Test Case 2: Target NOT in array
        System.out.println("========== TEST CASE 2 ==========");
        String[] words2 = {"Hello", "world", "from", "Java"};
        WordChecker checker2 = new WordChecker(words2, 4, "Python");
        
        System.out.println("Words: Hello, world, from, Java");
        System.out.println("Expected count: 4");
        System.out.println("Target word: Python");
        System.out.println();
        
        System.out.println("isWithin(): " + checker2.isWithin());
        System.out.println("Expected: false");
        System.out.println();
        
        System.out.println("sameNumber(): " + checker2.sameNumber());
        System.out.println("Expected: true");
        System.out.println();
        
        System.out.println("totalChar(): " + checker2.totalChar());
        System.out.println("Expected: 18 (5+5+4+4)");
        System.out.println();
        
        
        // Test Case 3: Wrong count
        System.out.println("========== TEST CASE 3 ==========");
        String[] words3 = {"AP", "Computer", "Science"};
        WordChecker checker3 = new WordChecker(words3, 4, "Computer");
        
        System.out.println("Words: AP, Computer, Science");
        System.out.println("Expected count: 4 (but array has 3!)");
        System.out.println("Target word: Computer");
        System.out.println();
        
        System.out.println("isWithin(): " + checker3.isWithin());
        System.out.println("Expected: true");
        System.out.println();
        
        System.out.println("sameNumber(): " + checker3.sameNumber());
        System.out.println("Expected: false (3 != 4)");
        System.out.println();
        
        System.out.println("totalChar(): " + checker3.totalChar());
        System.out.println("Expected: 17 (2+8+7)");
        System.out.println();
        
        
        // Test Case 4: Single word
        System.out.println("========== TEST CASE 4 ==========");
        String[] words4 = {"Java"};
        WordChecker checker4 = new WordChecker(words4, 1, "Java");
        
        System.out.println("Words: Java");
        System.out.println("Expected count: 1");
        System.out.println("Target word: Java");
        System.out.println();
        
        System.out.println("isWithin(): " + checker4.isWithin());
        System.out.println("Expected: true");
        System.out.println();
        
        System.out.println("sameNumber(): " + checker4.sameNumber());
        System.out.println("Expected: true");
        System.out.println();
        
        System.out.println("totalChar(): " + checker4.totalChar());
        System.out.println("Expected: 4");
        System.out.println();
    }
}
