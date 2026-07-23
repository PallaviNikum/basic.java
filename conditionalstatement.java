
public class conditionalstatement {
    public static void main(String[] args) {

        //if statement
        // positive number Q=1
        int num = 10;
        if (num >= 0) {
            System.out.println("positive");
        }

        // voting eligible Q=2
        int age = 18;
        if (age >= 18) {
            System.out.println("eligible");
        }

        //divisible by 5 Q=3
        int a = 5;
        int b = 5;
        if (num % 5 == 0) {
            System.out.println("divisible of 5");
        }

        // student scored Q=4
        int score = 100;
        if (score >= 100) {
            System.out.println("perfect score");
        }

        // character uppercase Q=5
        char ch = 'A';
        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("uppercase letter");
        }

        // if else statements
        //even-odd Q=1
        num = 7;
        if (num % 2 == 0) {
            System.out.println("even");
        } else {
            System.out.println("odd");
        }

        // voting Q=2
        age = 16;
        if (age >= 18) {
            System.out.println("eligible");
        } else {
            System.out.println("not eligible");
        }

        // positive negative Q=3
        num = -15;
        if (num >= 0) {
            System.out.println("positive");
        } else {
            System.out.println("negative");
        }

        //leap year Q=4
        num = 2024;
        if (num % 4 == 0) {
            System.out.println("leap year");
        } else {
            System.out.println("not leap year");
        }

        // password Q=5
        String input = "java123";
        String correctpassword = "java123";

        if(input.equals(correctpassword)){
            System.out.println("login successful");
        }
        else {
            System.out.println("login faild");
        }


        // IF-ELSE-IF
        //  GRADE Q=1
        int Score = 85;
        if (Score >= 90) {
            System.out.println("+A Grade");
        } else if (Score >= 80) {
            System.out.println("B Grade");
        } else if (Score >= 70) {
            System.out.println("C Grade");
        } else if (Score >= 60) {
            System.out.println("D Grade");
        } else if (Score >= 50) {
            System.out.println("F");
        }

        // MENU Q=2
        int price = 3500;
        if (price >= 5000) {
            System.out.println("20% Discount");
        } else if (price >= 3000) {
            System.out.println("15% Discount");
        } else if (price >= 1000) {
            System.out.println("10 Discount");
        }

        //EMPLOYEE BONUS Q=3
        int bonus = 6;
        if (bonus >= 10) {
            System.out.println("20% bonus");
        } else if (bonus >= 5) {
            System.out.println("10% bonus");
        } else if (bonus >= 2) {
            System.out.println("5% bonus");
        } else if (bonus <= 2) {
            System.out.println("no bonus");
        }

        //TEMPERATURE Q=4
        int temperature = 25;
        if (temperature >= 40) {
            System.out.println("very hot");
        } else if (temperature >= 30) {
            System.out.println("hot");
        } else if (temperature >= 20) {
            System.out.println("pleasant");
        } else if (temperature <= 10) {
            System.out.println("cold");
        }

        // category Q=5
        int category = 27;
        if (category >= 30) {
            System.out.println("obese");
        } else if (category >= 25) {
            System.out.println("overweight");
        } else if (category >= 18.5) {
            System.out.println("normal");
        }

        //DAY Q=1
        int day = 3;
        switch (day) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuseday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
        }


           //CALCULATOR Q=2
        int choice =1;
         a = 10;
         b = 20;
        switch (choice){
            case 1 :
                System.out.println("result =" +(a + b));
                break;

            case 2 :
                System.out.println("result =" +(a - b));
                break;

            case 3 :
                System.out.println("result =" +(a * b));
                break;

            case 4 :
                System.out.println("result =" +(a / b));
                break;

            default:
                System.out.println("invalid choice");
        }

        //month Q=3
        int month = 8;
        switch(month){

            case 1 :
                System.out.println("january");
                break;

            case 2 :
                System.out.println("february");
                break;

            case 3 :
                System.out.println("march");
                break;

            case 4 :
                System.out.println("april");
                break;

            case 5 :
                System.out.println("may");
                break;

            case 6 :
                System.out.println("june");
                break;

            case 7 :
                System.out.println("july");
                break;

            case 8 :
                System.out.println("august");
                break;

            default:
                System.out.println("invalid month");
        }

        // vowel Q=4
        char C = 'e';
        switch(ch){

            case 'a':
                System.out.println("vowel");
                break;

            case 'e':
                System.out.println("vowel");
                break;

            case 'i':
                System.out.println("vowel");
                break;

            case 'o':
                System.out.println("vowel");
                break;

            case 'u':
                System.out.println("vowel");
                break;

            default:
                System.out.println("consonant");
        }

        // MENU Q=5
        int menu =2;
        switch(menu){

            case 1 :
                System.out.println("chack balance");
                break;

            case 2 :
                System.out.println("deposite selected");
                break;

            case 3 :
                System.out.println("withdraw");
                break;

            case 4 :
                System.out.println("exit");
                break;

            default:
                System.out.println("invalid choice");

        }
    }
    }
