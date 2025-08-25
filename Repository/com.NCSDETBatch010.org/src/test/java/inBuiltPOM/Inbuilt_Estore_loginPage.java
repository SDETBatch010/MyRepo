package inBuiltPOM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

//R1 - CReate the individual class for each webpage
public class Inbuilt_Estore_loginPage {
	
	WebDriver driver;
	
//R-2 : to provide the webelement information into automate.
	
	@FindBy(how = How.ID, using = "email_address")
	
	WebElement email;
	
	@FindBys ({
		@FindBy(xpath = "(//div[@class = 'form-group'])[2]"),
		@FindBy(name = "password")
		})
		WebElement pws;
	
	@FindAll({
		@FindBy(tagName = "button"),
		
		@FindBy(xpath = "//button[contains(text(), 'Login')]")
				
	})
	WebElement LoginBTn;
	
	// R-3 Create individual methods for each WebElement based on WebElement Type
	
	public void eterEstoreEmail() {
		
		email.clear();
		email.sendKeys("automateranga@gmail.com");
		
			}
	public void enterEstorePassword() {
		pws.clear();
		pws.sendKeys("Test@098");
	}
	
	public void clickonEstoreLoinBtn() {
		LoginBTn.click();
	}

	// R-4 Create contstructor to intial the current class WebDriver Object
	
	public Inbuilt_Estore_loginPage(WebDriver d) {
		this.driver = d;
		PageFactory.initElements(driver, this);
	}
	

}