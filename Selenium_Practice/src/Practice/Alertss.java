package Practice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertss {
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "D:\\\\Selenium\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("https://demo.automationtesting.in/Alerts.html");
		WebElement ok =driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button"));
	ok.click();
	Alert aa= driver.switchTo().alert();
	aa.accept();
	
	driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
	WebElement okc=driver.findElement(By.xpath("//button[text()='click the button to display a confirm box ']"));
	okc.click();
	driver.switchTo().alert();
	aa.dismiss();
	System.out.println("Good");
	
	driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
	driver.findElement(By.xpath("//button[text()='click the button to demonstrate the prompt box ']")).click();
	Thread.sleep(2000);
	driver.switchTo().alert();
	
	aa.sendKeys("Automation tesing done");
	Thread.sleep(2000);
	aa.accept();
	
	
	
	}

}
