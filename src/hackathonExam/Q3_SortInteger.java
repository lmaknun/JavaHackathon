package hackathonExam;

import java.util.Arrays;
import java.util.Scanner;
//	Given an array of integers, sort the integer values
public class Q3_SortInteger {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of elements: ");
		int size = sc.nextInt();
		int[] numbers = new int [size];
		System.out.println("Enter " + size + " integers:");
		for(int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
           // System.out.print(numbers[i]);
        }
		System.out.println();
		Arrays.sort(numbers); 
		System.out.println("Sorted array: " + Arrays.toString(numbers));
//        System.out.println("Sorted array: " );
//        for(int num : numbers) {
//            System.out.print(num + " ");
//        }
        sc.close();
	}

}
