package PopUp;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingSimpleAlertInSBI {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://retail.sbi.bank.in/retail/login.htm");
		
		//contextClick()--> Right-click on the current mouse location
        //perform() → executes the action
		Actions actions = new Actions(driver);
		actions.contextClick().perform();
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		
		driver.findElement(By.partialLinkText("CONTINUE TO LOGIN")).click();

	}

}
