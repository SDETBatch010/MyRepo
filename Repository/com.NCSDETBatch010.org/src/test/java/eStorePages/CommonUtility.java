package eStorePages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//R-1
public class CommonUtility {
	WebDriver driver;
	
//R-2
	By commonSearch = By.xpath("//input[@id = \'hero-demo\']");
	
	By eStoreLogout = By.xpath("//div[@class='login']//a");
	
//	By eStoreLogout1 = By.linkText("Logout");
	
// R-3
	
	public void clickonSearch() {
		driver.findElement(commonSearch).click();
		
	}
	
	public void doLogout() {
		
		driver.findElement(eStoreLogout).click();
	}
	
	public void openEstoreLoginPage() {
		
		driver.get("https://estore-obse.com/auth/login");
	}
	
	public void browerMaximize() {
		
		driver.manage().window().maximize();
	}
	
	public void addSynch() {
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
	
	public void tearDown() {
		
		driver.quit();
	}
	
	//R-4 - Secret
	public CommonUtility(WebDriver d) {
		this.driver = d;
	}
}
