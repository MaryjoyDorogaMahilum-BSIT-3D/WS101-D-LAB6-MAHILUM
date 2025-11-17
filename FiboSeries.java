import java.util.Scanner;

public class FiboSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms (N): ");
        int m = sc.nextInt();

        int first = 0, second = 1;

        System.out.println("Fibonacci Series up to " + m + " terms:");

        for(int i = 1; i <= m; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
    }
}