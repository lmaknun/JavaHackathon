package hackathonExam;

import java.util.Scanner;

//Q17.  WJP to find total number of integers, upper case and lower case character in the give string
public class Q17_UpperLowercaseInteger {

	public static void main(String[] args) {
		int count1=0,count2=0,count3=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string: ");
		String str = sc.nextLine();
		int n = str.length();
		for(int i=0; i<n; i++){
			if(Character.isUpperCase(str.charAt(i))) //str.charAt(i) -- This part accesses a specific character from the str string at the index i.
				count1++; //This line increments a variable named count1 by one. This variable is intended to keep track of the total number of Upper case characters
			else if(Character.isLowerCase(str.charAt(i))) 
				count2++;
			else if (Character.isDigit(str.charAt(i)))
				count3++;
		}
		System.out.println("The lenght of the String is " + str.length());
		System.out.println("Total number of Uppercase: " +count1);
		System.out.println("Total number of Lowercase: " +count2);
		System.out.println("Total number of Digits: " + count3);

		sc.close();
	}

}

//Character.isUpperCase() -- It takes a character as an argument and returns true if the character is an uppercase letter
