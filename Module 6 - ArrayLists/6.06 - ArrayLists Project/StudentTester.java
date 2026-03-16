/**
 * StudentTester.java
 * Author: Charles Goncharov-Pitts
 * Date: February 10, 2026
 * 
 * Purpose: This class tests the Student class and demonstrates various ArrayList operations
 *          including traversal, replacement, insertion, and deletion of Student objects in a gradebook.
 */

import java.util.ArrayList;

public class StudentTester {
    
    public static void main(String[] args) {
        // Initialize the ArrayList of Student objects with 5 students
        ArrayList<Student> gradebook = new ArrayList<Student>();
        
        // Create 5 Student objects with first and last names and 5 quiz scores
        gradebook.add(new Student("Alice Johnson", 70, 80, 90, 80, 90));
        gradebook.add(new Student("Bob Smith", 80, 85, 90, 85, 88));
        gradebook.add(new Student("Charlie Brown", 87, 79, 89, 99, 90));
        gradebook.add(new Student("Diana Prince", 85, 80, 85, 88, 89));
        gradebook.add(new Student("Ethan Hunt", 81, 85, 90, 93, 80));
        
        // Display initial gradebook
        System.out.println("Starting Gradebook:\n");
        printGradebook(gradebook);
        
        // Test 1: Replace a student's name with a new name
        System.out.println("\n\nReplacing Bob Smith with Robert Smith:\n");
        replaceStudentName(gradebook, "Bob Smith", "Robert Smith");
        printGradebook(gradebook);
        
        // Test 2: Replace a student's quiz grade with a new one
        System.out.println("\n\nReplacing Charlie Brown's quiz 2 score with 95:\n");
        replaceQuizGrade(gradebook, "Charlie Brown", 2, 95);
        printGradebook(gradebook);
        
        // Test 3: Replace a student with another student
        System.out.println("\n\nReplacing Ethan Hunt with Fiona Green:\n");
        replaceStudent(gradebook, "Ethan Hunt", "Fiona Green", 85, 90, 88, 92, 87);
        printGradebook(gradebook);
        
        // Test 4: Insert a new student before another student
        System.out.println("\n\nInserting George Wilson before Diana Prince:\n");
        insertStudent(gradebook, "Diana Prince", "George Wilson", 88, 91, 86, 89, 85);
        printGradebook(gradebook);
        
        // Test 5: Delete a student by name
        System.out.println("\n\nDeleting Robert Smith from gradebook:\n");
        deleteStudent(gradebook, "Robert Smith");
        printGradebook(gradebook);
        
        System.out.println("\n\nAll tests completed successfully!");
    }
    
    /**
     * Traverses through the ArrayList and prints each element in a neat table format
     * @param gradebook The ArrayList of Student objects
     */
    public static void printGradebook(ArrayList<Student> gradebook) {
        System.out.printf("%-20s%6s%6s%6s%6s%6s\n", "Student name", "Q1", "Q2", "Q3", "Q4", "Q5");
        System.out.println("----------------------------------------------------------");
        for (Student student : gradebook) {
            System.out.println(student);
        }
    }
    
    /**
     * Replaces a student's name with a new name
     * @param gradebook The ArrayList of Student objects
     * @param studentName The name of the student to find
     * @param newName The new name to replace with
     */
    public static void replaceStudentName(ArrayList<Student> gradebook, String studentName, String newName) {
        for (Student student : gradebook) {
            if (student.getName().equals(studentName)) {
                student.setName(newName);
                return;
            }
        }
    }
    
    /**
     * Replaces one quiz grade for a student with a new grade
     * @param gradebook The ArrayList of Student objects
     * @param studentName The name of the student
     * @param quizNumber The quiz number (1-5) to replace
     * @param newScore The new quiz score
     */
    public static void replaceQuizGrade(ArrayList<Student> gradebook, String studentName, int quizNumber, int newScore) {
        for (Student student : gradebook) {
            if (student.getName().equals(studentName)) {
                student.setQuiz(quizNumber, newScore);
                return;
            }
        }
    }
    
    /**
     * Replaces a student with another student in the ArrayList
     * @param gradebook The ArrayList of Student objects
     * @param nameToReplace The name of the student to replace
     * @param newName The new student's name
     * @param q1 Quiz 1 score for new student
     * @param q2 Quiz 2 score for new student
     * @param q3 Quiz 3 score for new student
     * @param q4 Quiz 4 score for new student
     * @param q5 Quiz 5 score for new student
     */
    public static void replaceStudent(ArrayList<Student> gradebook, String nameToReplace, 
                                     String newName, int q1, int q2, int q3, int q4, int q5) {
        for (int i = 0; i < gradebook.size(); i++) {
            if (gradebook.get(i).getName().equals(nameToReplace)) {
                Student newStudent = new Student(newName, q1, q2, q3, q4, q5);
                gradebook.set(i, newStudent);
                return;
            }
        }
    }
    
    /**
     * Inserts a new student before another student in the ArrayList
     * @param gradebook The ArrayList of Student objects
     * @param nameToFind The name of the student to insert before
     * @param newName The new student's name
     * @param q1 Quiz 1 score for new student
     * @param q2 Quiz 2 score for new student
     * @param q3 Quiz 3 score for new student
     * @param q4 Quiz 4 score for new student
     * @param q5 Quiz 5 score for new student
     */
    public static void insertStudent(ArrayList<Student> gradebook, String nameToFind, 
                                    String newName, int q1, int q2, int q3, int q4, int q5) {
        for (int i = 0; i < gradebook.size(); i++) {
            if (gradebook.get(i).getName().equals(nameToFind)) {
                Student newStudent = new Student(newName, q1, q2, q3, q4, q5);
                gradebook.add(i, newStudent);
                return;
            }
        }
    }
    
    /**
     * Finds a student by name and deletes that student from the ArrayList
     * @param gradebook The ArrayList of Student objects
     * @param studentName The name of the student to delete
     */
    public static void deleteStudent(ArrayList<Student> gradebook, String studentName) {
        for (int i = 0; i < gradebook.size(); i++) {
            if (gradebook.get(i).getName().equals(studentName)) {
                gradebook.remove(i);
                return;
            }
        }
    }
}
