package hackathonExam;
import java.util.Scanner;

//Q19. WJP to display number of occurrence of all character
public class Q19_NumberOfOccurence3 { 

public static void main(String[] args) {
	Scanner sc = new Scanner (System.in);
	System.out.println("Enter a word: ");
	String str=sc.nextLine();
	int[] occured=new int[127]; //Array for ASCII characters -- American Standard Code for Information Interchange, A character encoding standard that assigns unique numerical values to letters, digits, punctuation marks, and other symbols.
	for(int i=0;i<str.length();i++){
		if(str.charAt(i)!=' ') //!= ' ': This part compares the character returned by number.charAt(i) to a space character (' '). 
			occured[str.charAt(i)]++;
			//System.out.print(str.charAt(i)); //--hello
		}
	//System.out.println();
	for(int j=0;j<occured.length;j++){
		if(occured[j]!=0){
			System.out.println((char)(j) + " occured "+occured[j]+ " times" );
		}
	}
	sc.close(); 
	}
}
