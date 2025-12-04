package hackathonExam;

import java.util.Scanner;

//Q22. WJP to convert int to string

public class Q22_ConvertIntToString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a int: ");
		int number = sc.nextInt();
		String a = String.valueOf(number);
		System.out.println("After converting to int: " + a);
		 sc.close();
	}

}
