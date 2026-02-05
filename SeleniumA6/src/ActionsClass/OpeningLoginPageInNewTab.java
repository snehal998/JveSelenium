package ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpeningLoginPageInNewTab {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement LoginLink = driver.findElement(By.linkText("Log in"));
		
		Actions actions = new Actions(driver);
		actions.keyDown(Keys.CONTROL).click(LoginLink).keyUp(Keys.CONTROL).perform();
	}

}
//this code first open in first window when we give keyDown(Keys.CONTROL) this will give the control in first window click on login
//keyUp(Keys.CONTROL).perform()--> this keyup give the control for 2nd window  and open the login page