package eStorePages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Estore_Stationery {
	
	WebDriver driver;
	
	By estoreStationery = By.xpath("//span[contains(text(),'Stationery')]");
	By estoreStationeryName = By.xpath("//input[@name='key']");
	By estoreStationerySearchBtn = By.tagName("button");
	
	//R-3
	public boolean estoreStioneryVerification() {
		
		boolean estorestation = driver.findElement(estoreStationery).isDisplayed();
		return estorestation;
	}
	
	public void enterestoreStationeryName() {
		driver.findElement(estoreStationeryName).sendKeys("book");
	}
	
	public void clickonenterEstoreStationerySearchBtn() {
		driver.findElement(estoreStationerySearchBtn).click();
	}
	
	//R-4 Secret
	public Estore_Stationery(WebDriver d) {
		
		this.driver = d;
	}
	

}
