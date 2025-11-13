package calculatorapp;

import java.util.Scanner;

import static calculatorapp.Calculator.calculate;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Simple Calculator App ");

        char choice;


        do {
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            System.out.print("Enter operator (+, -, *, /, %): ");
            char operator = scanner.next().charAt(0);

            double result = calculate(num1, num2, operator);
            System.out.println("Result: " + result);

            System.out.print("Do you want to perform another calculation? (y/n): ");
            choice = scanner.next().charAt(0);

            System.out.println("-----------------------------------");
        } while (choice == 'y' || choice == 'Y');

        System.out.println(" Thank you for using the Calculator!");
        scanner.close();
    }

}
