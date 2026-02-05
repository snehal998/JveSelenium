package webElementsMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isSelectedToVerifyAnElementIsSelectedOrNot {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		
		WebElement penCheckBox = driver.findElement(By.xpath("//input[@value='Pen'and @name]"));
		System.out.println( penCheckBox.isSelected()? "penCheckBox is Selected": "penCheckBox is not Selected");
		
		WebElement bookCheckBox = driver.findElement(By.xpath("//input[@value='Book']"));
		System.out.println( bookCheckBox.isSelected()? "bookCheckBox is Selected": "bookCheckBox is not Selected");
	}

}
