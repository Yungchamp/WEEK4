import java.util.Scanner;
import java.util.Random;

public class game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        
        int secret = rand.nextInt(20) + 1; // 1–20 inclusive
        int attempts = 0;
        int guess = 0;
        
        System.out.println("Welcome to the Number Guessing Game!");
        
        while (guess != secret) {
            System.out.print("Enter your guess (1-20): ");
            guess = scanner.nextInt();
            attempts++;
            
            if (guess > secret) {
                System.out.println("Too high!");
            } else if (guess < secret) {
                System.out.println("Too low!");
            } else {
                System.out.println("Congratulations!");
            }
        }
        
        System.out.println("You guessed the number in " + attempts + " attempt(s).\n");
        scanner.close();
    }
}
