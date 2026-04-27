import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            Player player = new Player(name);
            Quiz quiz = new Quiz(player);

            quiz.start();

            System.out.print("\nDo you want to play again? (yes/no): ");
            String choice = scanner.nextLine().trim();

            if (!choice.equalsIgnoreCase("yes")) {
                System.out.println("Thanks for playing!");
                break;
            }
        }

        scanner.close();
    }
}