package hackathonExam;

import java.util.Scanner;

//Q23. WJP to differentiate input as string, int or bool
public class Q23_DifferentiateInput {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an input:");
         // Check for integer
        if (scanner.hasNextInt()) {
            int intValue = scanner.nextInt(); //The .hasNextInt() method returns true if and only if the very next input can be interpreted as an int value, and then proceeds no further
            System.out.println("Input is an Integer: " + intValue);
        } 
        // Check for boolean
        else if (scanner.hasNextBoolean()) { 
            boolean boolValue = scanner.nextBoolean();
            System.out.println("Input is a Boolean: " + boolValue);
        }
        // If not an int or boolean, treat as a String
        else {
            String stringValue = scanner.nextLine(); // Use nextLine() to capture the entire line
            System.out.println("Input is a String: " + stringValue);
        }

        scanner.close();
	}
}
