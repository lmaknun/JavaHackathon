package hackathonExam;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;
//Q.31 Read a file content and write it to a new file in reverse order.(reverse line 1-10 to line 10-1)
public class Q31_FileReadWriteReverseOrder {
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter input file name: ");
        String inputFile = sc.nextLine();
        System.out.print("Enter output file name: ");
        String outputFile = sc.nextLine();
         BufferedReader bufreader = new BufferedReader(new FileReader(inputFile));
        ArrayList<String> lines = new ArrayList<>();
        String line;
		while((line = bufreader.readLine())!=null) {
			lines.add(line);
			//System.out.println(line);
		}
		bufreader.close();
		BufferedWriter bufwriter = new BufferedWriter(new FileWriter(outputFile));  
        for (int i = lines.size() - 1; i >= 0; i--) {
            	bufwriter.write(lines.get(i));
            	bufwriter.newLine();
            }
            bufwriter.close();
            System.out.println("File written in reverse order successfully!");
            
        sc.close();

	}

}
