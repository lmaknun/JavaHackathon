package hackathonExam;

import java.util.Scanner;

//Q30. Write a function to find out longest palindrome in a given string?
public class Q30_LongestPalindrome {
	public static String revString(String str) {
		return new StringBuilder(str).reverse().toString();
	}
	public static boolean isPalindrome(String str) {
		return str.equals(revString(str));
	}
	public static String longestPalindrome(String str) {
		String longest ="";
		int n = str.length();

		for(int i=0; i<n; i++) {
			for (int j=i+1; j<=n; j++) {
				String sub = str.substring(i,j);
				if (isPalindrome(sub) && sub.length() > longest.length()){
					longest = sub;
				}
			}
		}
		return longest;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String: ");
		String input = sc.next();
		String result = longestPalindrome(input);	    	
		System.out.println("Longest Palindrome: " + result);
		sc.close();

	}

}
