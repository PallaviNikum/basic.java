
import java.util.Scanner;

class add {

    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);

        //addition, multiplication, subtraction, division of two numbers
        System.out.println("Enter first num1");
        int num1 = Scan.nextInt();

        System.out.println("Enter Second num2");
        int num2 = Scan.nextInt();

        int add = num1 + num2;
        int multiply = num1 * num2;
        int sub = num1 - num2;
        int div = num1 / num2;

        System.out.println("addition =" + add);
        System.out.println("multiply =" + multiply);
        System.out.println("sub =" + sub);
        System.out.println("div=" + div);

        //average of three numbers
        int m1 = 70;
        int m2 = 90;
        int m3 = 80;
        int total = m1 + m2 + m3;
        double average = total / 3.0;

        System.out.println("total marks =" + total);
        System.out.println("average =" + average);

        //cube of a number
        int num = 5;
        int cube = num * num;

        System.out.println("cube=" + cube);

        //odd or even number
        if (num == 0) {
            System.err.println("number is even");
        } else {
            System.out.println("number is odd");

        }

        //positive or negative number
        if (num > 0) {
            System.out.println("number is postive");
        } else if (num < 0) {
            System.out.println("number is negative");
        } else {
            System.out.println("number is zero");

            //square of a number
            num = 4;
            int square = num * num;

            System.out.println("square=" + square);
        }
    }
}
