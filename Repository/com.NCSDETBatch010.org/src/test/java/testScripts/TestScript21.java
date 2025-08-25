package testScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript21 {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(5000);
		List<WebElement> tRows = driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr"));
		int rCount = tRows.size();
		System.out.println("No of Rows are:" +rCount);
		List<WebElement> tCols = driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr[2]/td"));
		int cCount = tCols.size();
		System.out.println("No of Cols are:" +cCount);
		Thread.sleep(5000);
		for(int r=2; r<=rCount; r++) {  // Rows Repetion
				for(int c=1; c<=cCount; c++) {
					
					String val = driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr["+r+"]/td["+c+"]")).getText();
					System.out.print(val+"  ");
									
				}
				driver.manage().timeouts().setScriptTimeout(Duration.ofSeconds(30));
				
				
				
			System.out.println();
		}
		driver.quit();	
		
		
	}

}
