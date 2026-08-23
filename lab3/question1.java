package lab3;
import java.util.Scanner;

public class question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] restaurants = {
            "A2B",
            "Barbeque Nation",
            "Empire",
            "Meghana Foods",
            "Burger King"
        };

        System.out.print("Enter restaurant to search: ");
        String search = sc.nextLine();

        // Case-insensitive search
        boolean found = false;

        for (String restaurant : restaurants) {
            if (restaurant.equalsIgnoreCase(search)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Restaurant Found");
        } else {
            System.out.println("Restaurant Not Found");
        }

        // Count total restaurants
        System.out.println("Total Restaurants = " + restaurants.length);

        // Find longest restaurant name
        String longest = restaurants[0];

        for (String restaurant : restaurants) {
            if (restaurant.length() > longest.length()) {
                longest = restaurant;
            }
        }

        System.out.println("Longest Name = " + longest);

        // Display restaurant list
        System.out.println("Available Restaurants:");
        for (String restaurant : restaurants) {
            System.out.println(restaurant);
        }

        sc.close();
    }
}
