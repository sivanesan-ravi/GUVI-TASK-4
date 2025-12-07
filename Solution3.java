package solutions;

import java.util.Scanner;

public class Solution3 {
    //Store name of weekdays in an array (starting from "Sunday" at 0 index). Ask day position from user and print day name. Handle array index out of bound exception and give proper message if user enters day index outside range(0-6).

    public static void main(String[] args) {
        storeName();
    }

    //input - enter day
    //output - sunday
    public static void storeName() {
    }

    public class Weekday {
        public static void main(String[] args) {
            String[] weekdays = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
            Scanner scanner = new Scanner(System.in);

            System.out.println("Enter day position (0-6): ");
            int dayPosition = scanner.nextInt();

            try {
                System.out.println("Day: " + weekdays[dayPosition]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid day position. Please enter a number between 0 and 6.");
            }
        }
    }
}

