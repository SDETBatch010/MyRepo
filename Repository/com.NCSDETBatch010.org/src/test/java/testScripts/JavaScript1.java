package testScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript1 {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		
		ChromeDriver driver1 = new ChromeDriver();
			
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
//		driver.findElement(By.id("Email")).clear();
		
		JavascriptExecutor execute = (JavascriptExecutor)driver;
		WebElement email = (WebElement)execute.executeScript("return document.getElementById('Email');");
		email.clear();
		Thread.sleep(5000);
		execute.executeScript("document.getElementById('Email').value=\"admin@yourstore.com\";");
		
		Thread.sleep(5000);
		
		execute.executeScript("document.getElementsByTagName('button')[0].click();");
		
		Thread.sleep(5000);
		
		driver.quit();

//		driver.findElement(By.tagName("button")).click();

	}

}
