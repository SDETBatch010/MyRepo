package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript12 {

	public static void main(String[] args) throws Exception {

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		WebElement element1 = driver.findElement(By.name("q"));

		boolean b1 = element1.isDisplayed();
		boolean b2 = element1.isEnabled();

		System.out.println(b1);
		System.out.println(b2);
		WebElement btn = driver.findElement(By.name("btnK"));
		boolean b3 = btn.isSelected();
		System.out.println(b3);
		driver.quit();

	}

}
