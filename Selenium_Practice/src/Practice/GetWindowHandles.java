package Practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandles {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "D:\\Selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
//		driver.get("https://the-internet.herokuapp.com/windows");
//		String w = driver.getWindowHandle();
//		driver.findElement(By.xpath("//a[text()='Click Here']")).click();
//		Set<String> win =driver.getWindowHandles();
//		for(String t : win) {
//			if(!(t.equals(w))) {
//				driver.switchTo().window(t);			}
//		}
//		System.out.println(driver.getCurrentUrl());
//		driver.close();
//		
//		
//	}
		
		

}}
