package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript11 {

	public static void main(String[] args) {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebElement SearchButton = driver.findElement(By.cssSelector("td[class='gsc-search-button']>input"));
		
		 String txtOnButton = SearchButton.getAttribute("value");
		 System.out.println(txtOnButton);
		 driver.quit();
		
		
	}

}
