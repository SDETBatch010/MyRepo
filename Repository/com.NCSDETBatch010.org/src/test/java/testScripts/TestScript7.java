package testScripts;

import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript7 {

	public static void main(String[] args) {

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");

		driver.manage().window().maximize();

		String sc = driver.getPageSource();
		String pageurl = driver.getCurrentUrl();
		String pagetitle = driver.getTitle();

		System.out.println("NC PAGE URL :: " +pageurl);
		System.out.println("NC PAGE TITLE :: " +pagetitle);
		System.out.println("NC PAGE SOURCECODE :: " +sc);
		driver.quit();

	}

}
