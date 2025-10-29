import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");

        // Input validation
        while (!sc.hasNextInt()) {
            System.out.println("That's not a valid number. Please enter an integer:");
            sc.next(); // Clear the invalid input
        }

        int a = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= a; i++) {
            sum = sum + i;
        }

        System.out.println("Sum of " + a + " natural numbers is " + sum);
        sc.close();
    }
}
