package ioPackExamples;

import java.io.File;

public class TestExample2 {

	public static void main(String[] args) {

		File f = new File("C:\\Users\\admin\\Documents\\Automation_Batch_010\\IOPackExamples");

		String[] allFiles = f.list();

		for (String file : allFiles) {

			System.out.println(file);

		}

	}

}
