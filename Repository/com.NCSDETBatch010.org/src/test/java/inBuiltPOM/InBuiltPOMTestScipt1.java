package inBuiltPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import eStorePages.CommonUtility;

public class InBuiltPOMTestScipt1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		CommonUtility common = new CommonUtility(driver);
		Inbuilt_Estore_loginPage inlp = new Inbuilt_Estore_loginPage(driver);
		
		common.browerMaximize();
		common.addSynch();
		common.openEstoreLoginPage();
		inlp.eterEstoreEmail();
		Thread.sleep(3000);
		inlp.enterEstorePassword();
		Thread.sleep(3000);
		inlp.clickonEstoreLoinBtn();
		Thread.sleep(3000);
		common.doLogout();
		Thread.sleep(3000);
		common.tearDown();

		
	}
	

}
