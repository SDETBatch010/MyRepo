package testNGExamples;

import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestExample7 {
	
	@Test(invocationCount = 10000, invocationTimeOut = 100)
	
	public void method() {
		System.out.println("IT Industry");
		
	}

}
