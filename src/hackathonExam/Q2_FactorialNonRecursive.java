package hackathonExam;

import java.util.Scanner;

//Q2.	write a program to find factorial (Non Recursive)

public class Q2_FactorialNonRecursive {
	public static void main(String[] args) {
		int n;
		int factNumber = 1;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any number: ");
		n = sc.nextInt();
		for(int i = 1; i <= n; i++)
		{
			factNumber = factNumber * i;
		}
		System.out.println("Factorial of " + n + " is " + factNumber);
		 sc.close();}
	
}
