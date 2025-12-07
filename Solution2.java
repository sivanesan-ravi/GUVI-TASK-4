package solutions;

public class Solution2 {
    //Create a class Voter(voterId, name, age)  with  parameterized constructor  should throw  a  checked/Unchecked exception if age is less than 18. The message of exception is "invalid age for voter"
    public static void main(String[] args) {

    }

    //input - voteId
    //output - 1,2
    public static void createClass() {
    }

    // User-defined unchecked exception for invalid age
    static class InvalidAgeException extends RuntimeException {
        public InvalidAgeException(String message) {
            super(message);
        }
    }

    public static class Voter {
        private int voterId;
        private String name;
        private int age;

        // Parameterized constructor
        public Voter(int voterId, String name, int age) {
            if (age < 18) {
                throw new InvalidAgeException("Invalid age for voter");
            }
            this.voterId = voterId;
            this.name = name;
            this.age = age;
        }

        // Getters
        public int getVoterId() {
            return voterId;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        // Display voter details
        public void display() {
            System.out.println("Voter ID: " + voterId);
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
        }

        public static void main(String[] args) {
            try {
                Voter v1 = new Voter(1, "John Doe", 25);
                v1.display();

                Voter v2 = new Voter(2, "Jane Doe", 16);
            } catch (InvalidAgeException e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }
    }
}



