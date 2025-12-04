package hackathonExam;

import java.util.Scanner;

//Q12. Write a program to check palindrome (MalayalaM) for both numbers and string?
public class PalindromeNumString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string: ");
		String str = sc.nextLine();
		int i=0;
				//flag=1;
		int j=str.length()-1;
		while(i<=j){
		if(str.charAt(i)==str.charAt(j)){ //Works for both characters and numbers
		i++;
		j--;
		}
		else{
		break;
		}
		}
		if(i>j){
		System.out.println(str+" is a palindrome");
		}
		else{
		System.out.println(str+ " is not a palindrome");
		}
		sc.close();
	}

}
