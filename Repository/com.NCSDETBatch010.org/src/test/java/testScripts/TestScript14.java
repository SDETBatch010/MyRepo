package testScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestScript14 {

	public static void main(String[] args) throws Exception {

//		WebDriver driver = new EdgeDriver();
		
		WebDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();
		
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		driver.manage().timeouts().setScriptTimeout(Duration.ofSeconds(30));
		
		Thread.sleep(8000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("Email"))));
		
		JavascriptExecutor execute = (JavascriptExecutor)driver;
		

		driver.findElement(By.tagName("button")).click();

//		Thread.sleep(3000);

		driver.quit();

	}

}
