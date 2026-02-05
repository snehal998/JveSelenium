package Syncronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingExplicitWaitShopperStack {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebDriverWait explicitwait = new WebDriverWait(driver, Duration.ofSeconds(15));
		driver.get("https://www.shoppersstack.com/products_page/57");
		driver.findElement(By.xpath("//input[@id='Check Delivery']")).sendKeys("411033");
		
		WebElement checkButton = driver.findElement(By.id("Check"));
		explicitwait.until(ExpectedConditions.elementToBeClickable(checkButton));
		checkButton.click();

	}

}
