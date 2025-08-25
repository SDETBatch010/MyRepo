package testScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class TestScript13 {

	public static void main(String[] args) throws Exception {
		
			ChromeDriver driver = new ChromeDriver();
//		EdgeDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(3000);
		
		WebElement drpbtn = driver.findElement(By.id("drop1"));
		boolean state = drpbtn.isEnabled();
		
		System.out.println(state);
		
		if(state) {
			drpbtn.click();
		}
		Thread.sleep(3000);
		
		////		WebElement chk1 = driver.findElement(By.id("checkbox1"));
//		WebElement chk2 = driver.findElement(By.id("checkbox2"));
//		
//		boolean status = chk2.isSelected();
//		
//		
//		System.out.println(status);
		
//		if(status) {
//			System.out.println("Checkbox is in selected");
//		}
//		else {
//			System.out.println("Checkbox is not selected");
//		}
		driver.quit();
		
		}
		
		
	}

