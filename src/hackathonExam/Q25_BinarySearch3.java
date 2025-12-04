package hackathonExam;

import java.util.Scanner;

//Q25. Write a program for binary search. And 5 i/p has to take from user as binary elements. //The program takes 5 integers as input
public class Q25_BinarySearch3 {
	
	public static int binarySearch(int[] arr, int key) {
		int left = 0, right = arr.length -1;
		while(left <=right) {
			int mid= (left + right) /2;
		
		
		if(arr[mid] == key) {
			return mid;
		}else if (arr[mid] <key) {
			left = mid + 1;
		} else {
			right = mid -1;
		}
		}
		return -1;
		
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//int[] arr = new int[5];		 
		sc.close();
	}

}















