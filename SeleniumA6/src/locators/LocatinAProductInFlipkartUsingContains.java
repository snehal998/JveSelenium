package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatinAProductInFlipkartUsingContains {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("Motorola Edge 60 pro");
		driver.findElement(By.xpath("//button[contains(@title,'Search for Products, Brands and More')]")).click();
		driver.findElement(By.xpath("//div[contains(text(),'MOTOROLA Edge 60 Pro (Pantone Sparkling Grape, 256 GB)')]")).click();

	}

}
