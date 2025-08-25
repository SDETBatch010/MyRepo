package ioPackExamples;

import java.io.File;
import java.io.IOException;

public class TestExample1 {

	public static void main(String[] args) throws IOException {

		File f = new File("C:\\Users\\admin\\Documents\\Automation_Batch_010\\IOPackExamples\\batchtest010.txt");

		if (!f.exists()) {
			f.createNewFile();
		} else {
			System.out.println("File Already Exist");
		}
		
		File f2 = new File("C:\\Users\\admin\\Documents\\Automation_Batch_010\\IOPackExamples\\job");
		f2.mkdir();

	}

}
