/**
 * Student Tester Class - manages array of Student objects
 * 
 * @author Charles Goncharov-Pitts
 * @date January 13, 2026
 * @purpose Create and display student quiz data with calculations
 */

public class StudentTester
{
    public static void main(String[] args)
    {
        // Create array of Student objects with quiz scores
        Student[] students = {
            new Student("Aaron", 92, 88),
            new Student("Devin", 78, 85),
            new Student("Denise", 93, 80),
            new Student("Eli", 92, 95),
            new Student("Jasmine", 91, 97)
        };
        
        // Display header
        System.out.printf("%-10s%8s%15s%18s%15s%n", 
                         "Name", "Quiz1", "Quiz2", "Difference", "Average");
        System.out.println("================================================================");
        
        // Display each student's data using toString() method
        for(Student s : students)
        {
            System.out.println(s);
        }
        
        System.out.println();
        
        // Additional calculations - demonstrating method calls
        
        // Find student with highest average
        Student topStudent = students[0];
        for(Student s : students)
        {
            if(s.calcAverage() > topStudent.calcAverage())
            {
                topStudent = s;
            }
        }
        System.out.println("Student with highest average: " + topStudent.getName() + 
                         " with " + String.format("%.1f", topStudent.calcAverage()));
        
        // Find student with most improvement
        Student mostImproved = students[0];
        for(Student s : students)
        {
            if(s.calcDifference() > mostImproved.calcDifference())
            {
                mostImproved = s;
            }
        }
        System.out.println("Most improved student: " + mostImproved.getName() + 
                         " (improved by " + String.format("%.1f", mostImproved.calcDifference()) + " points)");
        
        // Calculate class average
        double classTotal = 0.0;
        for(Student s : students)
        {
            classTotal += s.calcAverage();
        }
        double classAverage = classTotal / students.length;
        System.out.printf("Class average: %.1f%n", classAverage);
        
        // Count how many students improved
        int improvedCount = 0;
        for(Student s : students)
        {
            if(s.hasImproved())
            {
                improvedCount++;
            }
        }
        System.out.println("Number of students who improved: " + improvedCount);
    }
}
