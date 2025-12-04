package hackathonExam;

import java.util.Scanner;
//Q4.	Given an array of integers check the Palindrome of the series.
public class PalindromeNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); //accept the number from the user
		System.out.println("Enter number: "); // display the msg to user to enter number

		int num = sc.nextInt(); // that number put it in variable num  accepting from sc.NextInt
		int orgNumber = num; //
		int reverse = 0; //need to reverse the num 
		int remainder=0;

		while(num!=0) {
			remainder = num % 10; //formula == calculates the remainder when an integer variable num is divided by 10 and stores the result in an integer variable named remainder.
			reverse = reverse * 10 + remainder; //formula
			num = num/10; //formula -- if 1234 = 123.4
			System.out.println(num);
		}
		//  System.out.println("The reverse of the given number is: "+ rev);
		if(orgNumber==reverse) {
			System.out.println( orgNumber + " Palindrome Number");
		}
		else {
			System.out.println( orgNumber + " Not palindrome Number");
		}
		 sc.close();
	}
}