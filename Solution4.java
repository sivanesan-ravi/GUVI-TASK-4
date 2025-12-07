package solutions;

import java.util.HashMap;
import java.util.Map;

public class Solution4 {
    //Create a HashMap where keys are student names (strings) and values  are  their  corresponding grades (integers). Create methods to add a new student, remove a student, and a new student, remove a student, and Display up a student's grade by name.
    public static void main(String[] args) {

    }

    //input - Grade
    //output - A
    public static void createHashMap() {
    }

    public class StudentGradeBook {
        private Map<String, Integer> studentGrades;

        public StudentGradeBook() {
            this.studentGrades = new HashMap<>();
        }

        // Method to add a new student
        public void addStudent(String name, int grade) {
            studentGrades.put(name, grade);
            System.out.println("Student added successfully!");
        }

        // Method to remove a student
        public void removeStudent(String name) {
            if (studentGrades.containsKey(name)) {
                studentGrades.remove(name);
                System.out.println("Student removed successfully!");
            } else {
                System.out.println("Student not found!");
            }
        }

        // Method to display a student's grade
        public void displayGrade(String name) {
            if (studentGrades.containsKey(name)) {
                System.out.println("Grade of " + name + ": " + studentGrades.get(name));
            }
        }
    }
}