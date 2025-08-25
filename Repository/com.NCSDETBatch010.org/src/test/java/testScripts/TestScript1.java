package testScripts;

import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript1 {

	public static void main(String[] args) throws Exception {
		// Launch the Chrome Browser
		ChromeDriver driver = new ChromeDriver();
		// open NC login page in opened browser
//		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		driver.get("https://www.irctc.co.in/nget/train-search");
		// maximize the browser.
		driver.manage().window().maximize();
		// Waiting
		Thread.sleep(5000);
		// close the browser
		driver.quit();

	}

}
