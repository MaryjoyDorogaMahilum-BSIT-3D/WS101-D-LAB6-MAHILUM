import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String input = sc.nextLine();

            String cleaned = input.replaceAll("\\s+", "").toLowerCase();

            String reversed = new StringBuilder(cleaned).reverse().toString();

            if (cleaned.equals(reversed)) {
                System.out.println(input + " is a palindrome.");
            } else {
                System.out.println(input + " is not a palindrome.");
            }
        }
    }
}
