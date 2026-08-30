import java.util.Scanner;

class Employee {
    int employeeId;
    String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    void updateDetails(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    void display() {
        System.out.println("Employee Record Updated");
    }
}

public class ThisKeyword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();
        String[] data = input.split(",");

        int employeeId = Integer.parseInt(data[0].trim());
        String name = data[1].trim();

        Employee e = new Employee(employeeId, name);
        e.updateDetails(employeeId, name);

        e.display();
    }
}