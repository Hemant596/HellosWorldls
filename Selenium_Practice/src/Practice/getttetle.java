package Practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class getttetle {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "D:\\Selenium\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("https://ui.freecrm.com/");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("hemant.hs828@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("2@Discus2@");
		driver.findElement(By.xpath("//div[text()='Login']")).click();
		Actions ac = new Actions(driver);
		ac.moveToElement(driver.findElement(By.xpath("//div[@id='main-nav']"))).perform();
		List<WebElement> allItems=driver.findElements(By.xpath("//div[@id='main-nav']//div"));
		for(int i=0;i<allItems.size();i++) {
			System.out.println(allItems.get(i).getText());
		}
		
		
		
		
	}}