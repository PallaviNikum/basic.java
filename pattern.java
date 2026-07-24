
public class pattern {

    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {

                System.out.print("*");
            }
            System.out.println("");

        }

        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {

                System.out.print("*");
            }
            System.out.println("");

        }

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {

                System.out.print("*");
            }
            System.out.println("");

        }

        int rows = 7;
        int cols = 4;

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {

                if (i == 1 || i == 4 || i == 7 || j == 1 || j == cols) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }

            }
            System.out.println();
        }

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {

                if (i == 1 || i == 5 || j == 1 || j == 5
                        || (i == 2 && j <= 4)
                        || (i == 3 && (j == 1 || j == 2 || j == 4 || j == 5))
                        || (i == 4 && j <= 4)) {

                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
