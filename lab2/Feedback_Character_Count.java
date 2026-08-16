package lab2;

import java.util.Scanner;

public class Feedback_Character_Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String feedback = sc.nextLine();

        if (feedback.isEmpty() || !feedback.matches("[a-zA-Z ]+")) {
            System.out.println("Invalid Feedback Message");
        } else if (feedback.length() > 500) {
            System.out.println("Feedback Exceeds Maximum Length");
        } else {
            System.out.println("Characters = " + feedback.length());
        }
    }
}
