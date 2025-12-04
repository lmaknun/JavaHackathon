package hackathonExam;

import java.util.Scanner;

//Q24. Write a program which inputs a positive natural number N and prints the possible consecutive number combinations, which when added give N.  
//INPUT:  N = 9  	OUTPUT:  4 + 5  		      2 + 3+ 4
public class Q24_ConsecutiveNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a positive natural number N: ");
		int N = sc.nextInt();

		for (int start = 1; start < N; start++) {
			int sum = start;
			StringBuilder sequence = new StringBuilder("" + start);
	
			// Add consecutive numbers
			for (int next = start + 1; next < N; next++) {
				sum += next;
				sequence.append(" + ").append(next);
				if (sum==N) {
					System.out.println(sequence);
				}
				else if (sum > N) {
				}
			}
		}
		sc.close();
	}

}
