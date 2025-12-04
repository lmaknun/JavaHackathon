package hackathonExam;

import java.util.Scanner;

//Q14. Given a string print the reverse of the words string.(Input:  Java Code Output: Code Java)
public class Q14_ReverseWord {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a string word: ");
        String str = scanner.nextLine();
        String [] reverseWord = str.split(" ");
        for(int i=reverseWord.length-1;i>=0;i--){
        	System.out.print(reverseWord[i]+ " ");
        	}
        scanner.close();
	}
}
