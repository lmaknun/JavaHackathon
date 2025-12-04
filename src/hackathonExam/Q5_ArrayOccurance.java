package hackathonExam;

import java.util.Scanner;

//Q5. Given an array prints the unique numbers and also print the number of occurrences of duplicate numbers.
public class Q5_ArrayOccurance {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of Array: ");
		int n = sc.nextInt();
		int arr[]= new int[n];
		System.out.println("Enter Array elments: ");
		for(int i =0; i<n; i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Occurence Number: ");
		boolean[] arr1 = new boolean[n];
		 for(int i = 0; i<n; i++) {
			 if (arr1[i]) {
				 continue;
			 }
			 int count = 1;
			 for(int j= i+1; j<n; j++) {
					if (arr[i]==arr[j]) {
						count++;
						arr1[j]=true;
						
					}
		}
		
		System.out.println(arr[i] + " occured " + count + " times ");
		sc.close();
		 }
	}}

