package hackathonExam;

import java.util.Scanner;
//Q12. Write a program to check palindrome (MalayalaM) for both numbers and string?
public class Q12_PalindromeStringNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string: ");
		String word1 = sc.nextLine();
		String word2 ="";
		for(int i=word1.length()-1; i>=0; i--) {
			word2 = word2+word1.charAt(i);
		}
		if(word1.equals(word2))
			System.out.println("It is Palindrome");
		else
			System.out.println("It is not a Palindrome");
		
		//Integer:
		System.out.println("Enter integer: ");
		int num = sc.nextInt();
		int r, sum = 0;
		int temp = num;
		while(num>0)
		{
			r = num%10;
			sum=(sum*10)+r;
			num=num/10;
		}
		if(temp==sum) {
			System.out.println("The number is Palindrome");
		}
		else
			System.out.println("The number is not a Palindrome");
		
		sc.close();

	}

}
