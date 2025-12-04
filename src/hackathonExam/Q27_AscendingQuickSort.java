package hackathonExam;

import java.util.Arrays;
import java.util.Scanner;

//Q27. WJP to perform ascending order Quick sort
public class Q27_AscendingQuickSort {
	  public static void quickSort(int[] arr, int low, int high) {
	        if (low < high) {
	            int pi = partition(arr, low, high); // pi is partitioning index
	            quickSort(arr, low, pi - 1);       // Sort elements before partition
	            quickSort(arr, pi + 1, high);      // Sort elements after partition
	        }
	    }
	    public static int partition(int[] arr, int low, int high) {
	        int pivot = arr[high]; // Choose the last element as pivot
	        int i = (low - 1);     // Index of smaller element

	        for (int j = low; j < high; j++) {
	            // If current element is smaller than or equal to pivot
	            if (arr[j] <= pivot) {
	                i++;
	                // Swap arr[i] and arr[j]
	                int temp = arr[i];
	                arr[i] = arr[j];
	                arr[j] = temp;
	            }
	        }
	        // Swap arr[i+1] and arr[high] (pivot)
	        int temp = arr[i + 1];
	        arr[i + 1] = arr[high];
	        arr[high] = temp;

	        return i + 1;
	    }
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter the number of elements: ");
	        int n = scanner.nextInt();

	        int[] arr = new int[n];
	        System.out.println("Enter the elements:");
	        for (int i = 0; i < n; i++) {
	        	//System.out.println (i);
	           // System.out.print("Element " + (i + 1) + ": ");
	            arr[i] = scanner.nextInt();
	        }

	        System.out.println("Original array: " + Arrays.toString(arr));

	        quickSort(arr, 0, n - 1);

	        System.out.println("Sorted array (ascending): " + Arrays.toString(arr));

	        scanner.close();

	    }	

}
