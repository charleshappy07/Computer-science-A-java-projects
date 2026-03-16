/**
 * Student Object Class - manages student quiz data
 * 
 * @author Charles Goncharov-Pitts
 * @date January 13, 2026
 * @purpose Store and calculate student quiz scores
 */

public class Student
{
    // Private instance variables
    private String name;
    private int quiz1;
    private int quiz2;
    
    // Constructor with parameters
    public Student(String name, int quiz1, int quiz2)
    {
        this.name = name;
        this.quiz1 = quiz1;
        this.quiz2 = quiz2;
    }
    
    // Getter methods
    public String getName()
    {
        return name;
    }
    
    public int getQuiz1()
    {
        return quiz1;
    }
    
    public int getQuiz2()
    {
        return quiz2;
    }
    
    // Setter methods
    public void setName(String name)
    {
        this.name = name;
    }
    
    public void setQuiz1(int quiz1)
    {
        this.quiz1 = quiz1;
    }
    
    public void setQuiz2(int quiz2)
    {
        this.quiz2 = quiz2;
    }
    
    // Method to calculate the difference between quiz2 and quiz1
    public double calcDifference()
    {
        return quiz2 - quiz1;
    }
    
    // Method to calculate the average of both quizzes
    public double calcAverage()
    {
        return (quiz1 + quiz2) / 2.0;
    }
    
    // Method to determine if student improved (quiz2 > quiz1)
    public boolean hasImproved()
    {
        return quiz2 > quiz1;
    }
    
    // toString method to format output
    public String toString()
    {
        return String.format("%-10s%8d%15d%18.1f%15.1f", 
                           name, quiz1, quiz2, calcDifference(), calcAverage());
    }
}
