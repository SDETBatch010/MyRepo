package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class TestScript23 {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(2000);
		WebElement firstNameTextBox = driver.findElement(By.cssSelector("[ng-model='FirstName']"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(firstNameTextBox)).sendKeys("Check Last Name");
		Thread.sleep(2000);
		driver.quit();
	}

}
