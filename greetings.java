import java.util.Scanner;
import java.nio.file.*;

public class greetings {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        String message = "Nice meeting you " + name + "! You are " + age + " years old. Have A Nice Day ! ";

        System.out.println(message);
        
        Files.writeString(Path.of("greeting.txt"), message);

        input.close();
    }
}
