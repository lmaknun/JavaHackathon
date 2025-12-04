package hackathonExam;

import java.util.Scanner;

//Q1. Consider there is a 3 Boolean variable called a, b, c. 
//Check if at least two out of three Booleans are true  
public class Q1_TrueFalseVariable {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value for a (boolean):");
		boolean a = sc.nextBoolean();
		System.out.println("Enter value for b (boolean):");
        boolean b = sc.nextBoolean();
        System.out.println("Enter value for c (boolean):");
        boolean c = sc.nextBoolean();
        if((a && b) || (b && c) || (a && c)) {
        	System.out.println("At least two out of three Booleans are true.");
        }
        else{
        	System.out.println("Less than two out of three Booleans are Not true.");
        }
        sc.close();
}

}
