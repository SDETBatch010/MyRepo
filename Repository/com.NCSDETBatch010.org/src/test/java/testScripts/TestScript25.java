package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;


public class TestScript25 {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(5000);
		WebElement SearchField = driver.findElement(By.name("q"));
		
		driver.findElement(RelativeLocator.with(By.className("gsc-search-button")).near(SearchField)).click();
		
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}
