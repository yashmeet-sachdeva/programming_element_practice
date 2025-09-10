

// Program to calculate area of a triangle in sq cm and sq inches
import java.util.Scanner;
class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base (in cm): ");
        double base = input.nextDouble();

        System.out.print("Enter height (in cm): ");
        double height = input.nextDouble();

        double areaCm = 0.5 * base * height;
        double areaInches = areaCm / (2.54 * 2.54);

        System.out.println("The area of the triangle is " + areaCm +
                           " square cm and " + areaInches + " square inches");

        input.close();
    }
}
