package hackathonExam;

import java.util.Scanner;

//Q13. Given a string print the reverse of the string.(Input:  Java Code Output: edoC avaJ)
public class Q13_ReverseString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String string = sc.nextLine();
             		
		for(int i = string.length()-1; i>=0;  i--) {
			System.out.print(string.charAt(i));
		}
		 sc.close();
	}

}
