package hackathonExam;
import java.util.Arrays;
import java.util.Scanner;

public class Q6_AseendingNumber {
	
//Q6. WJP to perform ascending order Selection  sort
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the total numbers: ");
		int num = sc.nextInt();
		int[] numbers = new int[num];
		System.out.print("Enter the numbers to sort: ");
		for(int i = 0; i<num; i++) {
			numbers[i] = sc.nextInt();	
			//System.out.println(numbers[i]);
		}
		Arrays.sort(numbers); 
        System.out.println("Sorted array: " + Arrays.toString(numbers));
        sc.close();
	}

}
