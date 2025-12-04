package hackathonExam;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
//Q15. Given a string print the unique words of the string.
public class Q15_PrintUniqueWord {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);
	        // Take input string
	        System.out.println("Enter a string:");
	        String text = sc.nextLine();
	        // Split the string into words (using spaces as delimiter)
	        String[] words = text.split("\\s+"); //split("\\s+") will split the string wherever one or more whitespace characters are found.
	        // Use a LinkedHashSet to store unique words (keeps insertion order)
	    	 Set<String> uniqueWords = new LinkedHashSet<>();
	        for (String word : words) {
	            uniqueWords.add(word.toLowerCase()); // optional: ignore case
	           // System.out.println(word);
	          }
	        // Print unique words
	        System.out.println("Unique words:");
	        for (String word : uniqueWords) {
	        	System.out.println(word);	            
	        }
	        sc.close();
		}
	}


	       
