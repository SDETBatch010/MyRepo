package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript8 {

	public static void main(String[] args) throws Exception {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		String ID = driver.getWindowHandle();
		Thread.sleep(5000);
		System.out.println(ID);
		Thread.sleep(5000);
		driver.findElement(By.tagName("button")).click();
		
		String getwindowID1 = driver.getWindowHandle();
		Thread.sleep(5000);
		System.out.println(getwindowID1);
		
		driver.quit();
		
	}

}
