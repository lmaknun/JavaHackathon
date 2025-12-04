package hackathonExam;
//Q16. Write a method that will remove given character from the String

import java.util.Scanner;

public class Q16_RemoveChar {

	public static String removeCharacter(String a, char c) {
        return a.replace(Character.toString(c), "");
    }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);	
		System.out.print("Enter a string: ");
		String string = sc.nextLine();
		System.out.print("Enter the character to remove: ");
		char remove = sc.next().charAt(0);
		String output = removeCharacter(string, remove);
		System.out.println("String after removing character: " + output);
		sc.close();
	}

}
