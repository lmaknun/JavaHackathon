package hackathonExam;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//Q19. WJP to display number of occurrence of all character

public class Q19_NumberOfOccurence2 { 

	
public static void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);

    // Input from user
    System.out.print("Enter a string: ");
    String str = sc.nextLine();

    // Convert to lowercase (optional, if you want case-insensitive count)
    // input = input.toLowerCase();

    // Map to store character occurrences
    Map<Character, Integer> charCountMap = new HashMap<>();

    // Count occurrences
    for (char c : str.toCharArray()) {
       // if (c != ' ') { // skip spaces (optional)
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1); //getOrDefault() method simplifies updating the count for each character
        }    

    // Display result
    System.out.println("Character occurrences:");
    for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
        System.out.println(entry.getKey() + " : " + entry.getValue());
    }

    sc.close();

}
	
}
