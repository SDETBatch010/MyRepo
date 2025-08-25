package testScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class TestScript16 { // select multiple options

	public static void main(String[] args) throws Exception {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		WebElement colorsListBox = driver.findElement(By.id("colors"));

		Select selectiondropdown = new Select(colorsListBox);

		List<WebElement> selectiondrpdwnoptions = selectiondropdown.getOptions();

		for (WebElement option : selectiondrpdwnoptions) {

			System.out.println(option.getText());
		}

		selectiondropdown.selectByIndex(3);
		Thread.sleep(2000);
		selectiondropdown.selectByValue("green");
		Thread.sleep(2000);
		selectiondropdown.selectByVisibleText("Red");
		Thread.sleep(2000);
		selectiondropdown.deSelectByContainsVisibleText("Green");
		Thread.sleep(2000);

		List<WebElement> selectedoptions = selectiondropdown.getAllSelectedOptions();
		for (WebElement selectedOption1 : selectedoptions) {

			System.out.println("Selected visible Text - " + selectedOption1.getText());

		}

		driver.quit();

	}

}
