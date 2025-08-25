package eStorePages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//Rule-1
public class Estore_LoginPage {
	
	WebDriver driver;

	//Rule-2
	By email = By.name("email_address");
	By pws = By.id("password");
	By loginBtn = By.tagName("button");
	
	//Rule-3
	public void enterEmail() {
		
		driver.findElement(email).clear();
		driver.findElement(email).sendKeys("automateranga@gmail.com");
	}
	
	public void enterPassword() {
		driver.findElement(pws).clear();
		driver.findElement(pws).sendKeys("Test@098");
	}
	
	public void clickOnLoginBtn() {
		driver.findElement(loginBtn).click();
	}
	
	//Rule-4  Secret
	
	public Estore_LoginPage(WebDriver d) {
		this.driver=d;
	}
	
}
