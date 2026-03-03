import java.util.Scanner;

public class dowhileloop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password;
        
        do {
            System.out.print("Enter password: ");
            password = scanner.nextLine();
        } while (!password.equals("1234"));
        
        System.out.println("Access Granted");
        scanner.close();
    }
}
