package eStoreTestScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import eStorePages.CommonUtility;
import eStorePages.Estore_HomePage_Verify;
import eStorePages.Estore_LoginPage;
import eStorePages.Estore_Stationery;

public class eStore_StationerySerach {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		
		CommonUtility common = new CommonUtility(driver);
		
		
		Estore_LoginPage elp = new Estore_LoginPage(driver);
		
		Estore_HomePage_Verify ehpv = new Estore_HomePage_Verify(driver);
		
		Estore_Stationery ess = new Estore_Stationery(driver);
		
		
		common.openEstoreLoginPage();
		common.browerMaximize();
		common.addSynch();
		
		elp.enterEmail();
		Thread.sleep(3000);
		elp.enterPassword();
		Thread.sleep(3000);
		elp.clickOnLoginBtn();
		Thread.sleep(3000);
		if(ehpv.verifyHomePage()) {
			
			ess.enterestoreStationeryName();
			ess.clickonenterEstoreStationerySearchBtn();
			Thread.sleep(3000);
		}
		else {
			
			System.out.println("Login process is not successfully");
		}
		
		common.doLogout();
		Thread.sleep(3000);
		common.tearDown();
		
		
	}

}
