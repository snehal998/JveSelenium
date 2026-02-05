package webElementsMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToFetchTheProductPrice {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
        WebElement SearchBox = driver.findElement(By.id("twotabsearchtextbox"));
        //1.getTagName()
        System.out.println(SearchBox.getTagName());
        SearchBox.sendKeys("samsung mobiles", Keys.ENTER);
        //driver.findElement(By.id("nav-search-submit-button")).click();
        //2.getText()
        WebElement price = driver.findElement(By.xpath("//span[contains(text(),'Galaxy S24 5G AI Smartphone (Marble Gray, 8GB, 128GB Storage)')]/../../../..//span[@class='a-price-whole']"));
        System.out.println(price.getText());
	}
}
