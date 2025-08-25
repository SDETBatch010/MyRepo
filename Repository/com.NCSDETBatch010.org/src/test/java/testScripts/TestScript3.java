package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript3 {

	public static void main(String[] args) throws Exception {

		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
//		driver.findElement(By.linkText("compendiumdev")).click();
		
//		driver.findElement(By.partialLinkText("compendium")).click();
		
//		driver.findElement(By.cssSelector("Address of the WebElement")).action();
		
		WebElement SearchBtn = driver.findElement(By.cssSelector("td[class='gsc-search-button']>input"));
		
		String textOnButton = SearchBtn.getAttribute("value");
		
		Thread.sleep(3000);
		System.out.println(textOnButton);
		
//		complink.click();
		
		driver.quit();		
		
	}

}
