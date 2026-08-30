import java.util.Scanner;
class Student {
    int studentId;
    String name;
    double cgpa;

    Student(int studentId, String name, double cgpa) {
        this.studentId = studentId;
        this.name = name;
        this.cgpa = cgpa;
    }

    void displayDetails() {
        System.out.println("Student Details Displayed");
    }
}

class StudentConstructor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();
        String[] data = input.split(",");

        int studentId = Integer.parseInt(data[0].trim());
        String name = data[1].trim();
        double cgpa = Double.parseDouble(data[2].trim());

        Student s = new Student(studentId, name, cgpa);

        s.displayDetails();
    }
}