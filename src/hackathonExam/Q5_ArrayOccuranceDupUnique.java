package hackathonExam;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
//Q5.	Given an array prints the unique numbers and also print the number of occurrences of duplicate numbers.
public class Q5_ArrayOccuranceDupUnique {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	 // Input array size
	        System.out.print("Enter the size of array: ");
	        int n = sc.nextInt();
	        int[] arr = new int[n];
	// Input array elements
	        System.out.println("Enter " + n + " elements:");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }
	// Use HashMap to store frequency
	        HashMap<Integer, Integer> map = new HashMap<>();
	        for (int num : arr) {
	            map.put(num, map.getOrDefault(num, 0) + 1);
	        }
    // Print unique numbers (occurs only once)
	        System.out.println("\nUnique numbers:");
	        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
	            if (entry.getValue() == 1) {
	                System.out.println(entry.getKey());
	            }
	        }
    // Print duplicates with occurrences
	        System.out.println("\nDuplicate numbers:");
	        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
	            if (entry.getValue() > 1) {
	                System.out.println(entry.getKey() + " occured " + entry.getValue() + " times");
	            }
	        }

	        sc.close();

	}

}
