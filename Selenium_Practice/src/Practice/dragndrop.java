package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragndrop {
	
	public static void main(String[] args) {
		System.setProperty("webDriver.chrome.driver", "D:\\Selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/#google_vignette");
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@src=\"../../demoSite/practice/droppable/photo-manager.html\"]")));
		String drags[]= {"//*[@id=\"gallery\"]/li[1]","//*[@id=\"gallery\"]/li[2]","//*[@id=\"gallery\"]/li[3]","//h5[text()='High Tatras 3']"};
		System.out.println(drags.length);
		WebElement drop = driver.findElement(By.xpath("//div[@id='trash']"));
		
		
	}
	

}
