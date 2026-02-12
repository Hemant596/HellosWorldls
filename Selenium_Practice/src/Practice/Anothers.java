package Practice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Anothers {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("WebDriver.chrome.driver", "D:\\Selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoblaze.com/cart.html");
		//Sign Up
		driver.findElement(By.xpath("//a[text()='Sign up']")).click();
		driver.findElement(By.xpath("//input[@id='sign-username']")).sendKeys("Hawsaaa");
		driver.findElement(By.xpath("//input[@id='sign-password']")).sendKeys("Sawaaaa");
		driver.findElement(By.xpath("//button[text()='Sign up']")).click();
		Thread.sleep(2000);
		
		Alert a =driver.switchTo().alert();
		a.accept();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		driver.findElement(By.xpath("//input[@id='loginusername']")).sendKeys("Hawsaaa");
		driver.findElement(By.xpath("//input[@id='loginpassword']")).sendKeys("Sawaaaa");
		driver.findElement(By.xpath("//button[@onClick='logIn()']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[text()=\"Home \"]")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//img[@src=\"imgs/galaxy_s6.jpg\"]//parent::a[@href=\"prod.html?idp_=1\"]")).click();
		
		driver.findElement(By.xpath("//a[text()=\"Add to cart\"]")).click();
		Thread.sleep(2000);
		a.accept();
		
		driver.findElement(By.xpath("//a[text()=\"Cart\"]")).click();
		driver.findElement(By.xpath("//button[text()=\"Place Order\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"name\"]")).sendKeys("Harsh");
		
		driver.findElement(By.xpath("//input[@id=\"country\"]")).sendKeys("India");
		driver.findElement(By.xpath("//input[@id=\"city\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"card\"]")).sendKeys("123412341222");
		driver.findElement(By.xpath("//input[@id=\"month\"]")).sendKeys("January");
		driver.findElement(By.xpath("//input[@id=\"year\"]")).sendKeys("2022");
		driver.findElement(By.xpath("//button[text()='Purchase']")).click();
		
		String vioce =driver.findElement(By.xpath("//p[@class=\"lead text-muted \"]")).getText();
		System.out.println(vioce);
	}

}
