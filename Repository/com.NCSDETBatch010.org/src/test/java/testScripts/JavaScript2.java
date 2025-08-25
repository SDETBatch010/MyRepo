package testScripts;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript2 {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().setScriptTimeout(Duration.ofSeconds(30));
		
		JavascriptExecutor execute = (JavascriptExecutor)driver;
		execute.executeScript("document.getElementById('Email').style.border=\"5px red solid\";");
		Thread.sleep(5000);
		execute.executeScript("document.getElementById('Email').style.background=\"Yellow\";");
		
		Thread.sleep(3000);
		execute.executeScript("window.scrollTo(0,200);");
		Thread.sleep(3000);
		execute.executeScript("window.scrollTo(0,200);");
		Thread.sleep(3000);
		execute.executeScript("window.scrollBy(0,200);");
		Thread.sleep(3000);
		
		execute.executeScript("document.getElementsByTagName('b')[0].scrollIntoView();");
		
		driver.quit();
		
		
		
	}

}
