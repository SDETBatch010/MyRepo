package ioPackExamples;

import java.io.File;
import java.io.FileWriter;

public class TestExample3 {

	public static void main(String[] args) throws Exception {

		File f = new File("HeroNames.txt");
		if (!f.exists()) {
			f.createNewFile();
		} else {
			System.out.println("File is Already Exist");
		}

		FileWriter fw = new FileWriter(f, true);
		fw.write("Mahendra");
		fw.write("Sireesha");
		fw.write("Ramya");
		fw.write("DadaKhalinder");
		fw.write("Ayush");
		fw.flush();
		fw.close();

	}

}
