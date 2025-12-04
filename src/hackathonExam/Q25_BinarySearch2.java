package hackathonExam;

import java.util.Arrays;
import java.util.Scanner;

//Q25. Write a program for binary search. And 5 i/p has to take from user as binary elements. //The program takes 5 integers as input
public class Q25_BinarySearch2 {
	
	public static void main(String[] args) {
		 try (Scanner sc = new Scanner(System.in)) {
			int size=5, i, search, first, last, middle;
			  int[] arr = new int[size];
			
			  System.out.print("Enter 5 Elements (in Ascending): ");
			  for(i=0; i<size; i++)
			  {
			     arr[i] = sc.nextInt();
			  }
			  System.out.println("The input array: " + Arrays.toString(arr));
			  System.out.print("Enter an Element to Search: ");
			  search = sc.nextInt();
			  
			  first = 0;
			  last = size-1;
			  middle = (first+last)/2;
			  
			  while(first<=last)
			  {
			     if(arr[middle]<search)
			     {
			        first = middle+1;
			     }
			     else if(arr[middle]==search)
			     {
			        System.out.println("\nThe element is available at Index No." +middle);
			        break;
			     }
			     else
			     {
			        last = middle-1;
			     }
			     middle = (first+last)/2;
			  }
			  
			  if(first>last)
			  {
			     System.out.println("\nThe element is not available in given array");
			  }
			   
			sc.close();
		 }

	}

}
