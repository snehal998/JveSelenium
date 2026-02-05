package locators;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class SvgLocatingWishListIconFlipkart {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("best phone under 5000",Keys.ENTER);
		//driver.findElement(By.xpath("//div[contains(text(),'IAIR S50 ')]/../../..//*[name()='svg'  and height='16' ]")).click();
        //driver.findElement(By.xpath("//div[contains(text(),'Nokia 6310 Dual')]/../../..//*[name()='svg']")).click();
		driver.findElement(By.xpath("//div[contains(text(),'Easyfone Royale 4G+')]/../../..//*[name()='svg']")).click();
	}
}