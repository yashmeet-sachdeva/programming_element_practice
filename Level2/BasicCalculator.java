
// Program to perform basic arithmetic operations using user input
import java.util.Scanner;

class BasicCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double number1 = input.nextDouble();
        System.out.print("Enter second number: ");
        double number2 = input.nextDouble();

        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        double division = number1 / number2;

        System.out.println("The addition of " + number1 + " and " + number2 + " is " + addition);
        System.out.println("The subtraction of " + number1 + " and " + number2 + " is " + subtraction);
        System.out.println("The multiplication of " + number1 + " and " + number2 + " is " + multiplication);
        System.out.println("The division of " + number1 + " and " + number2 + " is " + division);
    }
}
