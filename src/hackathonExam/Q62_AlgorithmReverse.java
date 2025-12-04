package hackathonExam;

import java.util.Scanner;

//Q 62. write an algorithm to reverse first 3 numbers, then next 3 numbers, then next 3 numbers, the number will be  based on var k. Array = [3,2,4,7,0,3,1,5,8, 4]       k=3       OutPut = [4,2,3,3,0,7,8,5,1,4]
public class Q62_AlgorithmReverse {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        // Input array size and elements
	        System.out.print("Enter size of array: ");
	        int n = sc.nextInt();
	        int arr[] = new int[n];
	        System.out.println("Enter " + n + " elements:");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }
	        // Input k value
	        System.out.print("Enter value of k: ");
	        int k = sc.nextInt();
	        // Reverse every k elements
	        for (int i = 0; i < n; i += k) {
	            int start = i;
	            int end = Math.min(i + k - 1, n - 1); // handle last group if < k
	            // Reverse the elements between start and end
	            while (start < end) {
	                int temp = arr[start];
	                arr[start] = arr[end];
	                arr[end] = temp;
	                start++;
	                end--;
	            }
	        }
	        // Print result
	        System.out.print("Output: ");
	        for (int i = 0; i < n; i++) {
	            System.out.print(arr[i] + " ");
	        }
	        sc.close();
	}

}
