package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript10 {

	public static void main(String[] args) throws Exception {

		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");

		Thread.sleep(3000);

		driver.findElement(By.id("Email")).clear();

		Thread.sleep(3000);

//		driver.findElement(By.id("Email")).sendKeys("admin@yourstore.com", Keys.TAB);

		WebElement npemail = driver.findElement(By.id("Email"));

		npemail.sendKeys("admin@yourstore.com", Keys.TAB);

		Thread.sleep(2000);

		WebElement nppassword = driver.findElement(By.name("Password"));

		nppassword.clear();

		Thread.sleep(2000);
		nppassword.sendKeys("admin", Keys.TAB);

		Thread.sleep(2000);

		String btnText = driver.findElement(By.tagName("button")).getText();

		System.out.println(btnText);

		String btnatt = driver.findElement(By.tagName("button")).getAttribute("class");

		System.out.println(btnatt);

		driver.findElement(By.tagName("button")).sendKeys(Keys.ENTER);

		Thread.sleep(3000);

		driver.quit();

	}

}
