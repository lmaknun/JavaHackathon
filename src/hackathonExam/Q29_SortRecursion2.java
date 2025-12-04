package hackathonExam;

import java.util.Arrays;

//Q29. WJP to perform Merge sort using recursion
public class Q29_SortRecursion2 {
	public static void margeSort(int[] arr) {
		if(arr==null || arr.length<=1) {
			return;
		}
		int midlen = arr.length/2;
		int[] left = Arrays.copyOfRange(arr, 0, midlen);
		int[] right = Arrays.copyOfRange(arr, 0, arr.length);
		margeSort(left);
		margeSort(right);
		sortAndMerge(arr,left,right);
	}

	public static void sortAndMerge(int[]arr, int[]left, int[]right) {
		int aIndex = 0, rIndex =0, lIndex=0;
		while(lIndex < left.length && rIndex<right.length) {
			if(left[lIndex] <= right[rIndex]) {
				arr[aIndex++] = left[lIndex++];
			}
			else {
				arr[aIndex++] = right[rIndex++];
			}

		}
		while (lIndex < left.length) {
			arr[aIndex++] = left[lIndex++];
		}
		while(rIndex < right.length) {
			arr[aIndex++] = right[rIndex++];

		}
	}
	public static void main(String[] args) {
		int[] arr= {4,8,5,2,6,1,9,3,7};
		System.out.println("Input Array : " + Arrays.toString(arr));
		margeSort(arr);
		System.out.println("\nSorted Array : " + Arrays.toString(arr));
}

}
