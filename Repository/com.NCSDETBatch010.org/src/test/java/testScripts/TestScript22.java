package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class TestScript22 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		Thread.sleep(5000);
		driver.findElement(By.id("input-email")).sendKeys("Kosmiktech@gmail.com");
		Thread.sleep(5000);
		WebElement passwordField = driver.findElement(By.id("input-password"));
		passwordField.sendKeys("12345");
		Thread.sleep(5000);
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(passwordField)).click();
		Thread.sleep(5000);
		driver.quit();
		
	}

}
