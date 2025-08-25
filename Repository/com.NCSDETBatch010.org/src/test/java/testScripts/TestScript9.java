package testScripts;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript9 {

	public static void main(String[] args) throws Exception {

		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		Thread.sleep(5000);

		String firstWndw = driver.getWindowHandle(); // first window ID

		System.out.println("First Browser Window ID:" + firstWndw);

		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text() = 'OrangeHRM, Inc']")).click();

		Thread.sleep(3000);

		Set<String> allids = driver.getWindowHandles();

		Thread.sleep(2000);

		System.out.println("All Browsers ID are:" + allids);

		Thread.sleep(3000);

		driver.quit();

	}

}
