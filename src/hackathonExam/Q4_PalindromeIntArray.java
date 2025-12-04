package hackathonExam;

import java.util.Scanner;

public class Q4_PalindromeIntArray {
//Q4. Given an array of integers check the Palindrome of the series
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);

		// Input array size
		System.out.print("Enter the size of the array: ");
		int n = sc.nextInt();
		int[] arr = new int[n];

		// Input array elements
		System.out.println("Enter the elements of the array:");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		// Check palindrome
		boolean isPalindrome = true;
		for (int i = 0; i < n / 2; i++) {
			if (arr[i] != arr[n - i - 1]) {
				isPalindrome = false;
				break;
			}
		}

		// Output result
		if (isPalindrome) {
			System.out.println("The array is a Palindrome");
		} else {
			System.out.println("The array is NOT a Palindrome");
		}

		sc.close();
	}

}
