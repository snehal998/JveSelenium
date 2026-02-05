package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class findingLocators {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://login.decathlon.net/");
		driver.findElement(By.linkText("Sign In")).click();
		driver.findElement(By.id("input-email")).sendKeys("snehalgautam0@gmail.com");
	}

}
