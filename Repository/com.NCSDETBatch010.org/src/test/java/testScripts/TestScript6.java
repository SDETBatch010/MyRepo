package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class TestScript6 {

	public static void main(String[] args) throws Exception {

		EdgeDriver driver = new EdgeDriver();

		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");

		Thread.sleep(5000);

		String pagetitle1 = driver.getTitle();

		String page1url = driver.getCurrentUrl();

		System.out.println("WebPage Title is:" +pagetitle1);
		System.out.println(page1url);

		Thread.sleep(3000);
		driver.findElement(By.tagName("button")).click();
		Thread.sleep(5000);
		String pagetitle2 = driver.getTitle();

		String page1url2 = driver.getCurrentUrl();

		System.out.println(pagetitle2);
		System.out.println(page1url2);
		
		driver.quit();

	}

}
