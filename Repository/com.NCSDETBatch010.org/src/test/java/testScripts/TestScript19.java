package testScripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript19 {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts");
		Thread.sleep(5000);
		driver.findElement(By.id("alertButton")).click();
		Alert popup = driver.switchTo().alert();
		Thread.sleep(5000);
		popup.accept();
		driver.switchTo().defaultContent();
		//Confirmation Pop-up
		driver.findElement(By.id("confirmButton")).click();
		Thread.sleep(5000);
		Alert popup2 = driver.switchTo().alert();
		String test = popup2.getText();
		System.out.println(test);
		Thread.sleep(3000);
		driver.switchTo().alert().dismiss();
		Thread.sleep(3000);
		driver.quit();
	}

}
