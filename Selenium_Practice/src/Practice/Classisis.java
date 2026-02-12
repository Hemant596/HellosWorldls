package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Classisis {
	
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "D:\\Selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("https://www.tranktechnologies.com/");
		WebElement verticals =driver.findElement(By.xpath("//li[@class=\"drop_down\"]//a[text()='Verticals']"));
		
		
		String[] main_Verticals= {"//strong[text()='Trading']","//strong[text()='Retail and Ecommerce']"
				,"//strong[text()='Healthcare']","//strong[text()='Fintech']","//strong[text()='Custom App']"};
		
		
		
		String[] trading  = {"//ul[@class='cm-flex cm-flex-wrap']//a[@class='mm-active'][normalize-space()='Stock Trading']",
				"//a[contains(text(),'Algo Trading')]","//a[text()='Paper Trading']",
				"//div[@class='tech-dev']//ul/li[4]//a[@href=\"https://www.tranktechnologies.com/custom-trading-software-development-company\"]",
				"//div[@class='tech-dev']//ul/li[5]//a[@href=\"https://www.tranktechnologies.com/cfd-trading-app-development-company\"]",
				"//div[@class='tech-dev']//ul/li[6]//a[@href=\"https://www.tranktechnologies.com/webportal-trading-development\"]",
                "//div[@class='tech-dev']//ul/li[7]//a[@href=\"https://www.tranktechnologies.com/stock-trading-development-in-massachusetts\"]"};
		
		String[] retailnEcom = {"//div[@class=\"tech-dev\"][2]//ul//li//a[@href=\"https://www.tranktechnologies.com/ecommerce-web-development-company-in-india\"]",
		"//div[@class=\"tech-dev\"][2]//ul//li[2]//a[@href=\"https://www.tranktechnologies.com/ecommerce-app-development\"]"};
		
		WebElement chat =driver.findElement(By.xpath("//*[@id=\"tawk-bubble-container\"]/div/img"));
		if(chat.isEnabled() && chat.isDisplayed())
		{
			driver.switchTo().frame(chat);
			driver.findElement(By.xpath(null));
		}
		
		}
		}
	

