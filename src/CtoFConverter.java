import java.util.Scanner;

public class CtoFConverter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double fahrenheit;
        double celsius;
        boolean done = false;

        do {
            System.out.println("Enter your Celsius value: ");
            if (in.hasNextDouble()) {
                celsius = in.nextDouble();
                fahrenheit = celsius * 9.0 / 5.0 + 32;
                System.out.println(fahrenheit + " degrees Fahrenheit");
                done = true;
            } else {
                System.out.println("Incorrect value type");
                in.next();
            }
        } while (!done);

        in.close();
    }
}
