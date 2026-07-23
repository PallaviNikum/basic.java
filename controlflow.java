
import java.util.Scanner;

public class controlflow {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // POSITIVE, NEGATIVE, ZERO
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        if (num > 0) {
            System.out.println("The number is positive");
        } else if (num < 0) {
            System.out.println("The number is negative");
        } else if (num == 0) {
            System.out.println("The number is zero");

        }

        // SHIPPING COST
        int amount = 75;

        if (amount >= 50) {
            if (amount >= 100) {
                System.out.println("Shipping Cost = $0 (Free Shipping)");
            } else {
                System.out.println("Shipping Cost = $5");
            }
        } else {
            System.out.println("Shipping Cost = $10");
        }

        // GENRE CODE
        int code = 2;

        switch (code) {
            case 1:
                System.out.println("Action");
                break;

            case 2:
                System.out.println("Comedy");
                break;

            case 3:
                System.out.println("Drama");
                break;

            default:
                System.out.println("Invalid Genre Code");
        }

        // ELIGIBILITY TO DRIVE
        int age = 20;
        boolean hasLicense = true;

        if (age >= 18) {
            if (hasLicense) {
                System.out.println("Eligible to Drive");
            } else {
                System.out.println("Not Eligible - No Driving License");
            }
        } else {
            System.out.println("Not Eligible - Under Age");
        }

        // SCORE
        int score = 85;

        switch (score / 10) {
            case 10:
            case 9:
                System.out.println("Grade A");
                break;

            case 8:
                System.out.println("Grade B");
                break;

            case 7:
                System.out.println("Grade C");
                break;

            case 6:
                System.out.println("Grade D");
                break;

            default:
                System.out.println("Grade F");
        }
    }
}
