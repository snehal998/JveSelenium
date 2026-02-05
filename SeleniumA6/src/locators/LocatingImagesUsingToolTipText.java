package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingImagesUsingToolTipText {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.partialLinkText("APPAREL & SHOES")).click();
		driver.findElement(By.cssSelector("img[title='Show details for Blue and green Sneaker']")).click();
		driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
	}

}
//partialLinkText is use when extra spaces in text
//cssSelector is used when img is present on webpage