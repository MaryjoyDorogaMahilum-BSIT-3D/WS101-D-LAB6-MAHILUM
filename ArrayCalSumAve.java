import java.util.Scanner;

public class ArrayCalSumAve {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] num = new int[5];
        int sum = 0;

        System.out.println("Enter 5 numbers:");
        for (int k = 0; k < 5; k++) {
            System.out.print("Number " + (k + 1) + ": ");
            num[k] = input.nextInt();
            sum += num[k];
        }

        double average = sum / 5.0;

        System.out.println("\nSum of numbers: " + sum);
        System.out.println("Average of numbers: " + average);

        input.close();
    }
}
