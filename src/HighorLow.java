import java.util.Scanner;
import java.util.Random;

public class HighorLow {
    public static void main(String[] args) {
        boolean done = false;
        Random randGen = new Random();
        int rand = randGen.nextInt(10) + 1;
        Scanner in = new Scanner(System.in);
        System.out.println("Guess a number between 1 and 10");

        do {
            if (in.hasNextInt()) {
                int guess = in.nextInt();

                if (guess == rand) {
                    System.out.println("The random number is " + rand);
                    System.out.println("Your guess was on the money!");
                    done = true;
                } else if (guess > rand) {
                    System.out.println("The random number is " + rand);
                    System.out.println("Your guess was high!");
                    done = true;
                } else {
                    System.out.println("The random number is " + rand);
                    System.out.println("Your guess was low!");
                    done = true;
                }

            } else {
                System.out.println("Please enter a valid integer.");
                in.next();
            }
        } while (!done);

        in.close();
    }
}
