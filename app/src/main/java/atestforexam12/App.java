package atestforexam12;


import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberService service = new NumberService();

        System.out.print("Enter a number (max 5 digits): ");
        try {
            int input = scanner.nextInt();
            
            if (service.isOriginalGreater(input)) {
                System.out.println("Result: Original number is GREATER than its reverse.");
            } else {
                System.out.println("Result: Original number is NOT greater than its reverse.");
            }
        } catch (Exception e) {
            System.out.println("Error: Please enter a valid 5-digit integer.");
        } finally {
            scanner.close();
        }
    }
}