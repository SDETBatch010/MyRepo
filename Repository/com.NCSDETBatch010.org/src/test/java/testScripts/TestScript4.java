package testScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript4 {

	public static void main(String[] args) {


		ChromeDriver driver = new ChromeDriver(); 
		

		driver.manage().window().maximize();

		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
//		WebElement email = driver.findElement(By.id("Email"));
		List<WebElement> allinput = driver.findElements(By.xpath("//div[@class='form-field']/descendant::input"));
		int count = allinput.size();
		System.out.println("all input tags count is :" + count);

	}

}
