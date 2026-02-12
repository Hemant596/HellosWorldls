package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Requestcallback {
	
	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "D:\\Selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("https://www.tranktechnologies.com/web-development-company-in-india");
		WebElement sel = driver.findElement(By.xpath("//form[@id=\"get_in_touch_banner\"]//div[4]//select[@name='service']"));
		Select sc = new Select(sel);
		sc.selectByContainsVisibleText("eCommerce Development");
		sc.selectByIndex(3);
		
		
		
	}

}
