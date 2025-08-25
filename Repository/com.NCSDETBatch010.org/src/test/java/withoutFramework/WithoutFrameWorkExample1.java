package withoutFramework;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WithoutFrameWorkExample1 {

	public static void main(String[] args)throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://estore-obse.com/auth/login");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		if(driver.findElement(By.name("email_address")).isDisplayed()) {
			driver.findElement(By.name("email_address")).sendKeys("automateranga@gmail.com");
			driver.findElement(By.id("password")).sendKeys("Test@098");
			driver.findElement(By.tagName("button")).click();
			
			Thread.sleep(3000);
			if (driver.findElement((By.xpath("//span[contains(text(),\"Hello\")]"))).isDisplayed());
			{
				driver.findElement((By.xpath("//span[contains(text(), 'Stationery')]"))).click();
						Thread.sleep(3000);
			}
			if(	driver.findElement(By.xpath("//input[@id='hero-demo']")).isDisplayed());
			{
				driver.findElement(By.xpath("//input[@id='hero-demo']")).sendKeys("book");
				driver.findElement(By.tagName("button")).click();
				Thread.sleep(3000);
				driver.findElement(By.xpath("//div[@class='login']//a")).click();
				Thread.sleep(3000);
			} 
			
			}
		else {
			System.out.println("Login page is not loaded");
			
			} 
			Thread.sleep(3000);
			driver.quit();
			
			
		}
	}


