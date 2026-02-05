package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dream11 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.dream11.com/fantasy-sports");
		WebElement frameElement = driver.findElement(By.className("send-sms-iframe"));
		driver.switchTo().frame(frameElement);
		
		//3. using frame(WebElement FrameElement)
		driver.findElement(By.id("regEmail")).sendKeys("9834985648");
		driver.findElement(By.linkText("GET APP LINK")).click();
		
		//4.defaultContent()
		//used to bring control back to main page or default content
		driver.switchTo().defaultContent();
		driver.findElement(By.linkText("Industry Overview")).click();
		

	}

}
