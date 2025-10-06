import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean done = false;
        double width =0;
        double height =0;

        do{
            System.out.print("Enter the width of the rectangle: ");
            if (in.hasNextDouble()) {
                width = in.nextDouble();
                done = true;
            } else {
                System.out.println("Please enter a valid number.");
                in.next();
            }
        }while (!done);

        done = false;

        do{
            System.out.print("Enter the height of the rectangle: ");
            if (in.hasNextDouble()) {
                height = in.nextDouble();
                done = true;
            } else {
                System.out.println("Please enter a valid number.");
                in.next();
            }
        }while (!done);

        double area = width * height;
        double perimeter = width+width + height+height;
        double diagonal = Math.sqrt(width * width + height * height);

        System.out.println("\nThe area of the rectangle is " + area + " and the perimeter of the rectangle is " + perimeter);
        System.out.println("\nThe diagonal is " + diagonal);

    }
}
