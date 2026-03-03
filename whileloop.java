import java.util.Scanner;

public class whileloop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter starting account balance: ");
        double balance = scanner.nextDouble();
        
        while (balance > 0) {
            System.out.print("Enter amount to withdraw: ");
            double withdrawal = scanner.nextDouble();
            
            balance -= withdrawal;
            System.out.printf("Balance after withdrawal: %.2f%n", balance);
        }
        
        System.out.println("Balance is zero or negative, no further withdrawals allowed.");
        scanner.close();
    }
}
