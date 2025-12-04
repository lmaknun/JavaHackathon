package hackathonExam;

public class ArrayDupNumbers {

	public static void main(String[] args) {
		int [] numbers = {1, 2, 5, 5, 6, 7,2};
		
		for (int i =0; i<numbers.length; i++ ) {
			
			for (int j = i; j<numbers.length; j++) {
				
				if((numbers[i]==numbers[j]) && (i != j)) {
					
					System.out.println("Duplicate Element: "+ numbers[j]);
				}
			}
		}
	}

}
