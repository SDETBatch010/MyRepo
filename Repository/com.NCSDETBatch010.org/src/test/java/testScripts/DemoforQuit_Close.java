package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoforQuit_Close {

	public static void main(String[] args) throws Exception {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebElement popuplink = driver.findElement(By.linkText("Open a popup window"));
		popuplink.click();
//		driver.close();
		
		driver.quit();

	}

}
