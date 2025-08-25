package testNGExamples;

import org.testng.IRetryAnalyzer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestExample14 implements ITestListener {
	

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getName()+ "This Test Method Start");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getName() + "This Test Method is success");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getName()+ "This test method is Failure");
				
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(result.getName()+ "This Test method is skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println(context.getName() +"This test Execution got started");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println(context.getName() + "This Test Exeuction got Finished");
	}
	

}
