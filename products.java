import java.util.ArrayList;
import java.util.Scanner;

public class products {
    public static void main(String[] args) {

        ArrayList<Product> productList = new ArrayList<>();

        productList.add(new Product("Milk", 50.00));
        productList.add(new Product("Bread", 30.10));
        productList.add(new Product("Butter", 65.00));
        productList.add(new Product("Coffee", 90.00));

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter minimum price: ");
            double minPrice = sc.nextDouble();

            productList.stream()
                    .filter(p -> p.price > minPrice)
                    .forEach(p -> System.out.println("Product: " + p.name + ", Price: " + p.price));

            long count = productList.stream()
                    .filter(p -> p.price > minPrice)
                    .count();

            System.out.println("Number of products more expensive than "
                    + minPrice + ": " + count);
        }
    }
}

class Product {
    String name;
    double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}
