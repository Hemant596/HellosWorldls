package Practice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class Screenshottt {
	
	public static void main(String[] args) throws IOException {
		
		System.setProperty("webDriver.chrome.driver", "D:\\\\Selenium\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("https://demo.automationtesting.in/Alerts.html");
		
		TakesScreenshot as=(TakesScreenshot)driver;
		File scr =as.getScreenshotAs(OutputType.FILE);
		File dest =new File("D:\\Selenium_Java\\Selenium_Practice\\Screenshots\\scren.png");
		Files.copy(scr, dest);
		driver.quit();
		

		
	}

}
