import java.util.Random;
public class MinMaxWhile {
    public static void main(String[] args) {

        Random rand = new Random();

        int count = 0;
        int number;


        number = rand.nextInt(100) + 1;
        int min = number;
        int max = number;

        System.out.println("Generated numbers:");


        System.out.print(number + " ");
        count++;

        while (count < 10) {
            number = rand.nextInt(100) + 1;
            System.out.print(number + " ");

            if (number < min) {
                min = number;
            }

            if (number > max) {
                max = number;
            }

            count++;
        }

        System.out.println("\n\nSmallest number = " + min);
        System.out.println("Largest number = " + max);
    }
}
