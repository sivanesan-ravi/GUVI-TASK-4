package solutions;

public class Solution1 {
    //Ramesh is developing a student management system for a university in this system, you have a Student class  to  represent  student information. You are asked to help Ramesh to handle exception which can  be  occurred into program according to following Scenarios:
    // class Student with attributes roll no, name, age and course. Initialize  values  through  parameterized constructors.
    // If the age of the student is not between  15  and  21 then generate  a  user-defined exception
    // If a name contains numbers or  special  symbols,  raise exception
    //Define  the  two  exception classes.
    public static void main(String[] args) {
        studentClass();
    }

    //input - roll no, course
    //output - 2 , BA
    public static void studentClass() {
    }

    // User-defined exception for invalid age
    static class InvalidAgeException extends Exception {
        public InvalidAgeException(String message) {
            super(message);
        }
    }

    // User-defined exception for invalid name
    static class InvalidNameException extends Exception {
        public InvalidNameException(String message) {
            super(message);
        }
    }

    public static class Student {
        private int rollNo;
        private String name;
        private int age;
        private String course;

        // Parameterized constructor
        public Student(int rollNo, String name, int age, String course) throws InvalidAgeException, InvalidNameException {
            if (age < 15 || age > 21) {
                throw new InvalidAgeException("Age must be between 15 and 21");
            }
            if (!name.matches("[a-zA-Z ]+")) {
                throw new InvalidNameException("Name should only contain letters and spaces");
            }
            this.rollNo = rollNo;
            this.name = name;
            this.age = age;
            this.course = course;
        }

        // Getters
        public int getRollNo() { return rollNo; }
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getCourse() { return course; }

        // Display student details
        public void display() {
            System.out.println("Roll No: " + rollNo);
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Course: " + course);
        }

        public static void main(String[] args) {
            try {
                Student s1 = new Student(1, "John Doe", 18, "BSc");
                s1.display();

                Student s2 = new Student(2, "Jane123", 20, "BA");
            } catch (InvalidAgeException | InvalidNameException e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }
    }

}

