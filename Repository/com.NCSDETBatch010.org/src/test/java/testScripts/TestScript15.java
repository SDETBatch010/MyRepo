package testScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript15 {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		WebElement countrydropdown = driver.findElement(By.id("country"));
//		Select selection = new Select(countrydropdown);
//		selection.selectByVisibleText("India");
		countrydropdown.click();
		Thread.sleep(2000);
		countrydropdown.sendKeys(Keys.DOWN);
//		selection.selectByIndex(3);
		Thread.sleep(2000);
		countrydropdown.sendKeys(Keys.DOWN);
		Thread.sleep(2000);
		countrydropdown.sendKeys(Keys.DOWN);

		Thread.sleep(2000);
		countrydropdown.sendKeys(Keys.DOWN);

//		selection.selectByValue("uk");
		Thread.sleep(2000);
		countrydropdown.sendKeys(Keys.ENTER);

//		List<WebElement> allopt = selection.getOptions();

//		int count = allopt.size();
		Thread.sleep(2000);

//		for (WebElement opt : allopt) {
//			String text = opt.getText();
//			System.out.println(text);
//		}

		driver.quit();

	}

}
