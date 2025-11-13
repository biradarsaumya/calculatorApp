package calculatorapp;

public class Calculator {

    public static double calculate(double a, double b, char operator) {
        double result = 0;

        switch (operator) {

            case '+':
                result = a + b;
                break;

            case '-':
                result = a - b;
                break;

            case '*':
                result = a * b;
                break;

            case '/':
                if (b != 0)
                    result = a / b;
                else
                    System.out.println(" Cannot divide by zero!");
                break;

            case '%':
                result = a % b;
                break;

            default:
                System.out.println(" Invalid operator!");
        }
       return result;
    }
}