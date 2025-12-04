package hackathonExam;

import java.util.Arrays;
import java.util.Scanner;

//Q5.	Given an array prints the unique numbers and also print the number of occurrences of duplicate numbers.
public class ArrayDupNumbers2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the total numbers: ");
		int num = sc.nextInt();
		int[] numbers = new int[num];
		System.out.print("Enter the numbers: ");
		for(int i = 0; i<num; i++) {
			for (int j = i; j<num; j++) {
				numbers[j] = sc.nextInt();
			//if ((numbers[i] == numbers[j]) && (i !=j)) {
				if ((numbers[i] == numbers[j]) ) {
					System.out.println("Duplicate numbers : "+ numbers[j]);
					}							
		}
		Arrays.sort(numbers); 
        System.out.println("Sorted numbers: " + Arrays.toString(numbers));
	}
    sc.close();
	}
}
