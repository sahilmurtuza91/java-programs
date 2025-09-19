package file_handling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CreatingFile {
public static void main(String[] args) {
	// file creation
	
//	File myfile=new File("Sahil.txt");
//	try {
//		myfile.createNewFile();
//	} catch (IOException e) {
//		System.out.println("Unable to create a file");
//		e.printStackTrace();
//	}
	
	
	// file write
	
//	try {
//		FileWriter filewrite = new FileWriter("Sahil.txt");
//		filewrite.write("This is my first java file which is written by us");
//		filewrite.close();
//	}
//	catch(IOException e) {
//		e.printStackTrace();
//	}
	
	
	// file read
	
	File myfile = new File("Sahil .txt");
	try {
		Scanner sc=new Scanner(myfile);
		while(sc.hasNextLine()) {
			String line = sc.nextLine();
			System.out.println(line);
			sc.close();
		}
	}
		catch(FileNotFoundException e) {
			e.printStackTrace();
		
	}
	
}
}
