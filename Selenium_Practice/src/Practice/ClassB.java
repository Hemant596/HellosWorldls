package Practice;

import org.openqa.selenium.WebDriver;

public class ClassB extends ClassA{

	WebDriver driver;
	public void show() {
		driver.get("https://www.facebook.com/");
	}

	public static void main(String[] args) {
		ClassB b= new ClassB();
		b.show();
	}

}
