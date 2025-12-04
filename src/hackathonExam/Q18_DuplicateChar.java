package hackathonExam;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q18_DuplicateChar {

	public static void main(String[] args) {
		  // Step 1: Read the string from the user
			Scanner scanner = new Scanner(System.in);
            System.out.print("Enter a string: ");
            String str = scanner.nextLine();
            
            // Step 2: Store character counts
            Map<Character, Integer> charCountMap = new HashMap<>();
            for (char ch : str.toCharArray()) {
                charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
                //System.out.println(ch);
            }
            
            // Step 3: Identify and display duplicate characters
            System.out.println("Duplicate characters:");
            for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
                if (entry.getValue() > 1) {
                    System.out.println(entry.getKey() + ": " + entry.getValue());
                }
            
        }
            scanner.close();
	}

}
