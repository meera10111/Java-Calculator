package works;

import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double num1;
        double num2 = 0;
        double result = 0;
        char operation;
        int stop;

        System.out.println("Calculator Program");
        System.out.println("Enter 1 after each operation to exit.");

        for (;;) {

            System.out.print("\nEnter first number: ");
            num1 = input.nextDouble();

            System.out.print("Enter operation (+,-,*,/,^,r): ");
            operation = input.next().charAt(0);

            if (operation != 'r') {
                System.out.print("Enter second number: ");
                num2 = input.nextDouble();
            }

            switch (operation) {

                case '+':
                    result = num1 + num2;
                    break;

                case '-':
                    result = num1 - num2;
                    break;

                case '*':
                    result = num1 * num2;
                    break;

                case '/':
                    if (num2 == 0) {
                        System.out.println("Cannot divide by zero.");
                        continue;
                    }
                    result = num1 / num2;
                    break;

                case '^':
                    result = Math.pow(num1, num2);
                    break;

                case 'r':
                    if (num1 < 0) {
                        System.out.println("Cannot calculate square root of a negative number.");
                        continue;
                    }
                    result = Math.sqrt(num1);
                    break;

                default:
                    System.out.println("Invalid operation.");
                    continue;
            }

            System.out.println("Result = " + result);

            System.out.print("\nEnter 1 to exit, or any other number to continue: ");
            stop = input.nextInt();

            if (stop == 1) {
                break;
            }
        }

        System.out.println("Thank you for using the calculator!");
        input.close();
    }
}