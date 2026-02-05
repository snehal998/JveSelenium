package ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingRightClickAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ilovepdf.com/");
		WebElement compressPDFLink = driver.findElement(By.linkText("COMPRESS PDF"));
		
		Actions actions = new Actions(driver);
		//actions.contextClick(compressPDFLink).perform();   //1.contextClick(WebElement Toget)
		actions.moveToElement(compressPDFLink).contextClick().perform();   //2.contextClick()

	}

}
//1.contextClick()---element ka cursore midpoint pe le jata hai aur ush elemnent pe right click krta h
//pehle cursor 0 pe hota hai 

//x axis me move karengey dragAndDrop(WebElement, int xoffset. int yoffset)