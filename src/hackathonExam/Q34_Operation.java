package hackathonExam;

import java.util.Scanner;

//Q34. Write a method to implement *, - , / operations. You should use only the + operator
public class Q34_Operation {

	// Method to implement subtraction using only addition
    public static int subtract(int a, int b) {
        // a - b is equivalent to a + (-b)
        // To get -b, we can represent it as adding -1 'b' times
        // This implementation assumes 'b' is non-negative for simplicity
        // For negative 'b', it would require more complex logic
        int negativeB = 0;
        for (int i = 0; i < b; i++) {
            negativeB = negativeB + (-1); // Simulating -b by adding -1 'b' times
        }
        return a + negativeB;
    }

    // Method to implement multiplication using only addition
    public static int multiply(int a, int b) {
        int result = 0;
        // Multiplication is repeated addition
        // a * b means adding 'a' to itself 'b' times
        for (int i = 0; i < b; i++) {
            result = result + a;
        }
        return result;
    }

    // Method to implement division using only addition (and subtraction, which is built on addition)
    public static int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero.");
        }
        int quotient = 0;
        int currentSum = 0;
        // Division is repeated subtraction, which is implemented using addition
        // We repeatedly subtract 'b' from 'a' and count how many times we can do it
        while (currentSum <= a) {
            currentSum = currentSum + b;
            if (currentSum <= a) { // Only increment quotient if we haven't exceeded 'a'
                quotient = quotient + 1;
            }
        }
        return quotient;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        System.out.println("Subtraction (num1 - num2): " + subtract(num1, num2));
        System.out.println("Multiplication (num1 * num2): " + multiply(num1, num2));
        
        try {
            System.out.println("Division (num1 / num2): " + divide(num1, num2));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}
