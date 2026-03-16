/**
 * Student.java
 * Author: Charles Goncharov-Pitts
 * Date: February 10, 2026
 * 
 * Purpose: This class represents a student with a name and five quiz scores.
 *          It provides methods to access and modify student information and quiz scores.
 */

public class Student {
    // Instance variables
    private String name;
    private int quiz1;
    private int quiz2;
    private int quiz3;
    private int quiz4;
    private int quiz5;
    
    /**
     * Constructor to initialize a Student object with a name and five quiz scores
     * @param name The student's name
     * @param quiz1 Score for quiz 1
     * @param quiz2 Score for quiz 2
     * @param quiz3 Score for quiz 3
     * @param quiz4 Score for quiz 4
     * @param quiz5 Score for quiz 5
     */
    public Student(String name, int quiz1, int quiz2, int quiz3, int quiz4, int quiz5) {
        this.name = name;
        this.quiz1 = quiz1;
        this.quiz2 = quiz2;
        this.quiz3 = quiz3;
        this.quiz4 = quiz4;
        this.quiz5 = quiz5;
    }
    
    /**
     * Gets a quiz score based on the quiz number (1-5)
     * @param quizNumber The quiz number (1-5)
     * @return The quiz score for the specified quiz number
     */
    public int getQuiz(int quizNumber) {
        if (quizNumber == 1) {
            return quiz1;
        } else if (quizNumber == 2) {
            return quiz2;
        } else if (quizNumber == 3) {
            return quiz3;
        } else if (quizNumber == 4) {
            return quiz4;
        } else if (quizNumber == 5) {
            return quiz5;
        }
        return -1;
    }
    
    /**
     * Sets a quiz score based on the quiz number (1-5) and new score
     * @param quizNumber The quiz number (1-5)
     * @param score The new quiz score
     */
    public void setQuiz(int quizNumber, int score) {
        if (quizNumber == 1) {
            quiz1 = score;
        } else if (quizNumber == 2) {
            quiz2 = score;
        } else if (quizNumber == 3) {
            quiz3 = score;
        } else if (quizNumber == 4) {
            quiz4 = score;
        } else if (quizNumber == 5) {
            quiz5 = score;
        }
    }
    
    /**
     * Gets the student's name
     * @return The student's name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Sets the student's name
     * @param name The new name for the student
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Returns a string representation of the Student with name and all quiz scores
     * @return Formatted string with student name and quiz scores
     */
    @Override
    public String toString() {
        return String.format("%-20s%6d%6d%6d%6d%6d", name, quiz1, quiz2, quiz3, quiz4, quiz5);
    }
}
