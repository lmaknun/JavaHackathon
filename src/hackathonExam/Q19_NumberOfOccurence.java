package hackathonExam;
import java.util.Scanner;

//Q19. WJP to display number of occurrence of all character
public class Q19_NumberOfOccurence { 

public static void main(String[] args) {
	
	Scanner sc = new Scanner (System.in);
	System.out.println("Enter a word: ");
	String str=sc.nextLine();
	int[] occured=new int[127]; // Array for ASCII characters

      // Iterate through each character of the string one by one
      for (char ch : str.toCharArray()) {
    	  occured[ch]++;
    	  //System.out.print(ch); //--hello
      }

      System.out.println("Character Occurrences:");

      // Print characters with non-zero counts
      for (int i = 0; i < occured.length; i++) {
          if (occured[i] > 0) {
              System.out.println((char) i + " : " + occured[i]);
          }
 
	}
	sc.close(); 
	}
}
