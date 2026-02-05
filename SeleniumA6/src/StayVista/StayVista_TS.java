package StayVista;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class StayVista_TS {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		
		driver.get("https://www.stayvista.com/");
		
		driver.findElement(By.xpath("//span[text()='Our Brands']")).click();
		driver.findElement(By.xpath("//img[@alt='Uber Luxury']")).click();
		Thread.sleep(3000);
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'later')]")));
		//WebElement btn = driver.findElement(By.id("secondaryButton."));
		//Actions actions = new Actions(driver);
		//actions.moveToElement(btn).click().perform();	
		//"//button[contains(text(),'later')]"
		
		driver.findElement(By.xpath("//button[text()='Explore The Collection']")).click();
		 

	}

}
