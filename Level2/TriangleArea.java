
// Program to calculate area of triangle in sq cm and sq in
import java.util.Scanner;

class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base of triangle (in cm): ");
        double base = input.nextDouble();
        System.out.print("Enter height of triangle (in cm): ");
        double height = input.nextDouble();


        double areaCm = 0.5 * base * height;
        double areaIn = areaCm / (2.54 * 2.54);

        System.out.println("The area of triangle in square cm is " + areaCm);
        System.out.println("The area of triangle in square inches is " + areaIn);
    }
}
