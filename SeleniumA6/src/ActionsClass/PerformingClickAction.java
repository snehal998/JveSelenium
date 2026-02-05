package ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingClickAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.reliancedigital.in/");
		WebElement button = driver.findElement(By.xpath("//button[@class='No thanks']"));
		//button.click();             //click() from WebElement
		 Actions actions = new Actions(driver);
		// actions.click(button).perform();     //1.click(WebElement) from actions
		 actions.moveToElement(button).click().perform();  //2.click() from actions

	}

}
//cursore 0 pe rahega wahase vo move hoga Webelement pe fir click hoga click(WebElement toget)
//click() ke liye firtst MoveToElement(WebElement target) method use krna hoga fir click() use kr skte
//cursore move to element