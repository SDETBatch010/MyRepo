package testScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript20 {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(5000);
		List<WebElement> trows = driver.findElements(By.xpath("//table[@name ='BookTable']/tbody/tr"));
		
		int rCount = trows.size();
		System.out.println("Total Rows count :" +rCount);
		List<WebElement> tcolms = driver.findElements(By.xpath("//table[@name ='BookTable']/tbody/tr[2]/td"));
		int ColCount= tcolms.size();
		System.out.println("Total Cols Count: " +ColCount);
		Thread.sleep(5000);
		
		for(int r=2; r<=rCount; r++) { //rows repetition
				for(int c=1; c<=ColCount; c++ ) { //cols repetition
					
					String val = driver.findElement(By.xpath("//table[@name ='BookTable']/tbody/tr["+r+"]/td["+c+"]")).getText();
					System.out.print(val+ "   ");
				}
				System.out.println();
		}
		driver.quit();
	}

}
