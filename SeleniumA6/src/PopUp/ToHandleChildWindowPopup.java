package PopUp;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleChildWindowPopup {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://omayo.blogspot.com/");
		//String parentWindowId = driver.getWindowHandle();
		
		driver.findElement(By.linkText("Open a popup window")).click();
		
		//allWindowIds store all the address parent and child webpages
		Set<String> allWindowIds = driver.getWindowHandles();
		
		String expectedChildWindowTitle = "New Window";
		//wi we store the allWindoIds in wi
		//Loop through all window IDs
		for(String wi : allWindowIds)
		{

			//Switch Selenium control to each window one by one
			driver.switchTo().window(wi);
			if(driver.getTitle().equals(expectedChildWindowTitle))
			{
				break;
			}
		}
		driver.close();
	}

}
//getWindowHandle-->give me the parent window address
//getWindowHandles-->it give all the addresess in the form of list












