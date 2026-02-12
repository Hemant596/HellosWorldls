package Practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExploreMoree {
	
	public static void main(String[] args) throws InterruptedException {
		int count=0;
		System.setProperty("webDriver.chrome.driver", "D:\\Selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("https://www.tranktechnologies.com/web-development-company-in-india");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 7000);");
		
		List<WebElement> lsit =driver.findElements(By.xpath("/html/body/section[13]/div/div/div/div"));
		for(int i=0;i<lsit.size();i++) {
		lsit.get(i).click();
		Thread.sleep(3000);
        count++;
	}
		System.out.println(count);

}}
