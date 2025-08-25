package eStorePages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//R-1
public class Estore_HomePage_Verify {
	
	WebDriver driver;
	//R-2
	By hmepage = By.xpath("//span[contains(text(), 'Hello')]");

	//R-3
	public boolean verifyHomePage() {
		boolean val = driver.findElement(hmepage).isDisplayed();
		return val;
	}
	
	//R-4 # Secret

	public Estore_HomePage_Verify(WebDriver d){
	this.driver = d;
	}

}
