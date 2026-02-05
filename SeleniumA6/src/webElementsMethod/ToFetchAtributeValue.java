package webElementsMethod;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToFetchAtributeValue {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
        WebElement emailTextBox = driver.findElement(By.id("email"));
        String email = "snehalgautam@gmail.com";
        emailTextBox.sendKeys("email");
        String enteredEmail = emailTextBox.getAttribute("Value");
        if(email.equals(enteredEmail))
        {
        	System.out.println("Email Entered successfuklly");
        }
        else
        {
        	System.err.println("Email is not enteed");
        }
        System.out.println("entering password");
	}

}
