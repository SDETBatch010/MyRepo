package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class TestScript24 {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(3000);
//		WebElement LastNameTextBox = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
//		WebElement FirstnameTextBox = driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(LastNameTextBox));
		WebElement addressArea = driver.findElement(By.cssSelector("[ng-model='Adress']"));
		WebElement LastNameText = driver.findElement(RelativeLocator.with(By.tagName("input")).above(addressArea));
		
		
		LastNameText.sendKeys("Checking Lastname through above method");
		Thread.sleep(3000);
		driver.quit();
		
		
		
	}

}
