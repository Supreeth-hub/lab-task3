import java.util.Scanner;

public class QuadraticSolver {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double a, b, c;
        double x1 = 0, x2 = 0;
        double delta;

        // Input
        System.out.print("Enter a: ");
        a = input.nextDouble();

        System.out.print("Enter b: ");
        b = input.nextDouble();

        System.out.print("Enter c: ");
        c = input.nextDouble();

        // Check if 'a' is zero
        if (a == 0) {
            System.out.println("This is not a quadratic equation (a cannot be 0).");
            return;
        }

        // Calculate delta
        delta = b * b - 4 * a * c;

        // Convert delta into cases: 1 (positive), 0 (zero), -1 (negative)
        int caseType;
        if (delta > 0) {
            caseType = 1;
        } else if (delta == 0) {
            caseType = 0;
        } else {
            caseType = -1;
        }

        // Switch statement
        switch (caseType) {

            case 1:
                x1 = (-b + Math.sqrt(delta)) / (2 * a);
                x2 = (-b - Math.sqrt(delta)) / (2 * a);

                System.out.printf("\na = %.2f\nb = %.2f\nc = %.2f\n", a, b, c);
                System.out.printf("x1 = %.2f\nx2 = %.2f\n", x1, x2);
                break;

            case 0:
                x1 = -b / (2 * a);

                System.out.printf("\na = %.2f\nb = %.2f\nc = %.2f\n", a, b, c);
                System.out.printf("x1 = x2 = %.2f\n", x1);
                break;

            case -1:
                System.out.printf("\na = %.2f\nb = %.2f\nc = %.2f\n", a, b, c);
                System.out.println("No real roots (delta < 0).");
                break;

            default:
                System.out.println("Unexpected error.");
        }

        input.close();
    }
}
