import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double tankGal =0;
        double fuelEff =0;
        double pricePerGal =0;
        boolean done = false;
        do {
            System.out.print("Enter how many gallons are in your tank: ");
            if (in.hasNextDouble()) {
                tankGal = in.nextDouble();
                done = true;
            } else {
                System.out.println("Please enter a valid number.");
                in.next();
            }
        } while (!done);

        done = false;
        do {
            System.out.print("Enter the fuel efficiency of your vehicle (mpg): ");
            if (in.hasNextDouble()) {
                fuelEff = in.nextDouble();
                done = true;
            } else {
                System.out.println("Please enter a valid number.");
                in.next();
            }
        } while (!done);

        done = false;
        do {
            System.out.print("Enter the price of fuel per gallon: ");
            if (in.hasNextDouble()) {
                pricePerGal = in.nextDouble();
                done = true;
            } else {
                System.out.println("Please enter a valid number.");
                in.next();
            }
        } while (!done);

        double costPer100Miles = 100 / fuelEff * pricePerGal;
        double distanceFullTank = tankGal * fuelEff;

        costPer100Miles = Math.round(costPer100Miles * 100.0) / 100.0;

        System.out.println("\nIt would cost you $" +costPer100Miles+ " to drive 100 miles.");
        System.out.println("\nYour car can drive a maximum distance of " +distanceFullTank+ " miles with a full tank.");
        in.close();
    }
}
