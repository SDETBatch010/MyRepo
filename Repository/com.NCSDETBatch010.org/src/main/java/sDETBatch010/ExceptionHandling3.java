package sDETBatch010;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class ExceptionHandling3 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		PrintWriter pw = new PrintWriter("‪C:\\Users\\admin\\Desktop\\Test1.txt");
		System.out.println("Hello");
		Thread.sleep(5000);
		System.out.println("Bye");
		
	}

}
