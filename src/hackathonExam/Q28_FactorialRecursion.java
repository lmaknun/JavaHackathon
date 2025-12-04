package hackathonExam;
//Q28. WJP to find factorial of a number using recursion
import java.util.Scanner;

public class Q28_FactorialRecursion {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int n = sc.nextInt();
		int factNumber = fact(n);
		System.out.println("Factorial of " + n + " is " + factNumber);
		 sc.close();
	}
		
		public static int fact(int num){
			if(num==1) {
				//System.out.println("factorial (" + num + ") = " + num + " * factorial \n");
			return 1;
			}
			else
				//System.out.println("factorial (" + num + ") = 1 \n");
				return num * fact(num-1);
		}
	}


	
	


