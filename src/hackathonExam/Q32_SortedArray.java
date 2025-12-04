package hackathonExam;

import java.util.Arrays;
import java.util.Scanner;

//Q32. You are given two sorted arrays, A and B, and A has a large enough buffer at the end to hold B. Write a method to merge B into A in sorted order.
public class Q32_SortedArray {
	 public static void mergeSortedArrays(int[] A, int n, int[] B, int m) {
	        // n is the actual number of elements in A (excluding buffer)
	        // m is the number of elements in B

	        int indexA = n - 1; // Pointer to the last actual element in A
	        int indexB = m - 1; // Pointer to the last element in B
	        int mergedIndex = n + m - 1; // Pointer to the last position in the merged array A

	        // Merge from the end of both arrays
	        while (indexA >= 0 && indexB >= 0) {
	            if (A[indexA] > B[indexB]) {
	                A[mergedIndex] = A[indexA];
	                indexA--;
	            } else {
	                A[mergedIndex] = B[indexB];
	                indexB--;
	            }
	            mergedIndex--;
	        }
	        // If there are remaining elements in B, copy them to A
	        while (indexB >= 0) {
	            A[mergedIndex] = B[indexB];
	            indexB--;
	            mergedIndex--;
	        }
	    }
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter the actual number of elements in array A: ");
	        int n = scanner.nextInt();

	        System.out.print("Enter the number of elements in array B: ");
	        int m = scanner.nextInt();

	        // Array A must have enough space for A and B
	        int[] A = new int[n + m];
	        int[] B = new int[m];

	        System.out.println("Enter " + n + " sorted elements for array A:");
	        for (int i = 0; i < n; i++) {
	            A[i] = scanner.nextInt();
	        }

	        System.out.println("Enter " + m + " sorted elements for array B:");
	        for (int i = 0; i < m; i++) {
	            B[i] = scanner.nextInt();
	        }

	        mergeSortedArrays(A, n, B, m);

	        System.out.println("Array A after merging B: " + Arrays.toString(A));

	        scanner.close();
	    }
}
