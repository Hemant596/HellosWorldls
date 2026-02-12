package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actiions {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "D:\\Selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.get("https://uncodemy.com/");
		Actions ac = new Actions(driver);
		WebElement cat =  driver.findElement(By.xpath("//span[text()=\"CATEGORIES\"]"));
		WebElement sotfT= driver.findElement(By.xpath("//menuitem[@class=\"SEt\"][3]"));
		ac.moveToElement(cat).perform();
		Thread.sleep(2000);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ac.moveToElement(sotfT).perform();
		driver.findElement(By.xpath("//a[text()=\"Automation Testing\"]")).click();
		
		
		
		
	}

}
