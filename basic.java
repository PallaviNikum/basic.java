
import java.util.Scanner;

public class basic {

    public void main(String[] args) {

        // Total Expense
        int food = 2000;
        int shopping = 5000;
        int travel = 3000;
        int total = (food + shopping + travel);

        System.out.println("food expense:" + food);
        System.out.println("shopping expense:" + shopping);
        System.out.println("travel expense:" + travel);
        System.out.println("total expense:" + total);

        //exam grades
        int john = 95;
        int sarah = 80;

        System.out.println("total marks:" + john);
        System.out.println("total marks:" + sarah);

        System.out.println("jonh == sarah:" + (john == sarah));
        System.out.println("jonh != sarah:" + (john != sarah));
        System.out.println("jonh > sarah:" + (john > sarah));
        System.out.println("jonh < sarah:" + (john < sarah));
        System.out.println("jonh >= sarah:" + (john >= sarah));
        System.out.println("jonh <= sarah:" + (john <= sarah));

        // weather check
        boolean sunshine = true;
        boolean warmth = true;

        if (sunshine && warmth) {
            System.out.println("suitable to go picnic");

        } else {
            System.out.println("suitable to go picnic");
        }

        // savings
        int saving = 5000;
        saving += 500;
        saving -= 100;
        saving *= 100;
        saving /= 600;

        System.out.println("total saving:" + saving);

        //
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int num = sc.nextInt();

        int square = num * num;
        System.out.println("square:" + square);

        // square
        sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();

        System.out.println("Enter your Favorite hobby");
        String hobby = sc.nextLine();
        String message = "Welcome" + name + "your favorite hobby is" + hobby + ".Enjoy your day!";

        System.out.println(message);

        // interest
        sc = new Scanner(System.in);

        System.out.print("Enter Principal Amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time Period: ");
        double time = sc.nextDouble();

        double simpleInterest = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + simpleInterest);

    }
}
