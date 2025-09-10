
// Program to convert distance in feet to yards and miles
import java.util.Scanner;

class DistanceConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Taking input
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        // Conversion factors
        double yards = distanceInFeet / 3;
        double miles = yards / 1760;

        // Displaying result
        System.out.println("The distance in yards is " + yards + " while the distance in miles is " + miles);
    }
}
