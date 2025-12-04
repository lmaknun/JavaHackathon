package hackathonExam;

import java.util.Scanner;

//Q18. WJP to display duplicate character in string

public class Q18_DuplicateString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string: ");
		String str = sc.next();
		int length = str.length();
		//convert a String object into a character array.
		char[]ch=str.toCharArray();
		for(int i = 0; i<length; i++) {
			for(int j=i+1; j<length; j++) {
				if(ch[i] == ch[j]) {
					System.out.println("Duplicate character are: "+ ch[j]);
					break;
				}
			}
		}
		 sc.close();
	}

}
