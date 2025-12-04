package hackathonExam;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//Q20. WJP to find total number of repeated integers, upper case and lower case character in the give string
public class Q20_RepeatedInt {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        // Input string
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        // Counters
        int numberOfUppercaseLetters = 0;
        int numberOfLowercaseLetters = 0;
        // For digits, track frequencies
        Map<Character, Integer> digitMap = new HashMap<>();
        for (char ch : str.toCharArray()) {
            if (Character.isUpperCase(ch)) {
            	numberOfUppercaseLetters++;
            } else if (Character.isLowerCase(ch)) {
            	numberOfLowercaseLetters++;
            } else if (Character.isDigit(ch)) {
                digitMap.put(ch, digitMap.getOrDefault(ch, 0) + 1);
            }
        }

        // Count repeated integers
        int numberOfDigit = 0;
        for (int count : digitMap.values()) {
            if (count > 1) {
            	numberOfDigit++;
            }
        }

        System.out.println("The lenght of the String is " + str.length());
        System.out.println("Number of Uppercase letters " + numberOfUppercaseLetters);
        System.out.println("Number of Lowercase letters " + numberOfLowercaseLetters);
        System.out.println("Number of repeated Digits " + numberOfDigit);
	     sc.close();
	}
}
