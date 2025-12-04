package hackathonExam;

import java.util.Scanner;

//import java.util.Map;
//import java.util.Scanner;
//import java.util.TreeMap;

public class Demo {

	public static void main(String[] args) {
/*		System.out.println("Enter a line of text: "); // i am a good boy
		Scanner input = new Scanner(System.in);
		String s = input.nextLine();
		input.close();
		TreeMap<String, Integer> list = new TreeMap<String, Integer>();
		for(String str : s.split(" "))
		{
			if(list.containsKey(str))
			{
				list.put(str, list.get(str)+1);
			}
			else
			{
				list.put(str, 1);
			}
		}
		for(Map.Entry e: list.entrySet())
		{
			if((int)e.getValue() == 1)
				System.out.println(e.getKey());
		}*/
//		 int num =5;
//		int remainder = num % 10;
//		System.out.println(remainder);
		
		int count=0,count2=0,count3=0;
        Scanner sc = new Scanner(System.in);
         String s = sc.nextLine();
         int n = s.length();
         for( int i=0; i<n;i++){
             if(Character.isUpperCase(s.charAt(i)))
                 count++;
             if(Character.isLowerCase(s.charAt(i))) 
             count2++;
             if(Character.isDigit(s.charAt(i)))
            	 count3++;
         }
             System.out.println(count);
             System.out.println(count2);
             System.out.println(count3);
         sc.close();
	}
}
