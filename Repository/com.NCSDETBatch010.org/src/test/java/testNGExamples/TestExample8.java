package testNGExamples;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestExample8 {
	@Test
	public void method1() {
		
		
		int a = 10;
		int b = 10;
////		if (a==b){
////			System.out.println("Both are same");
////		}else
////		{
//		
//		System.out.println("Both are Different");
//	}
		Assert.assertEquals(a==b, false , "Both are not same");
		System.out.println("Hello Darling");
		System.out.println("Bye Baby");

}
	
}