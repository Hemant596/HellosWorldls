package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploaddd {
	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "D:\\Selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.get("https://demo.automationtesting.in/Register.html");
		WebElement el =driver.findElement(By.xpath("//input[@id=\"imagesrc\"]"));
		el.sendKeys("C:\\Users\\hemantsh\\Downloads\\Hemant_Resumes.pdf");
	}

}
