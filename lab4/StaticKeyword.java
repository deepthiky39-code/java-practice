import java.util.Scanner;

class CollegeStudent {
    static String collegeName = "ABC College";

    void displayCollege(String message) {
        System.out.println(message);
    }
}

public class StaticKeyword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        CollegeStudent s1 = new CollegeStudent();
        CollegeStudent s2 = new CollegeStudent();
        CollegeStudent s3 = new CollegeStudent();

        if (input.equals("Student 1")) {
            s1.displayCollege("College Name Displayed");
        } 
        else if (input.equals("Student 2")) {
            s2.displayCollege("Same College Name Displayed");
        } 
        else if (input.equals("Student 3")) {
            s3.displayCollege("Same College Name Displayed");
        }
    }
}