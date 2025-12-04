package hackathonExam;

import java.util.Scanner;

//Q21. WJP to convert string to int

public class Q21_ConvertStringToInt {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String a = sc.nextLine();
		int number = Integer.parseInt(a);
		System.out.println("After converting to int: " + number);
		 sc.close();
	}

}
