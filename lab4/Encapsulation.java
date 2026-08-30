import java.util.Scanner;

class Product {
    private int productId;
    private double price;

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public double getPrice() {
        return price;
    }

    void displayCreated() {
        System.out.println("Product Record Created");
    }

    void displayUpdated() {
        System.out.println("Product Record Updated");
    }

    void displayDetails() {
        System.out.println("Product Details Displayed");
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        Product p = new Product();

        if (input.equals("Product ID=101")) {
            p.setProductId(101);
            p.displayCreated();
        } 
        else if (input.equals("Update Price")) {
            p.setPrice(1000.0);
            p.displayUpdated();
        } 
        else {
            p.displayDetails();
        }
    }
}