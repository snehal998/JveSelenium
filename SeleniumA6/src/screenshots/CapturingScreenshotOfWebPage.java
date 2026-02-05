package screenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;



public class CapturingScreenshotOfWebPage {

	public static void main(String[] args) throws IOException {
		//this is write for screenshot
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.yamaha-motor-india.com/");
	
		//step1
		TakesScreenshot ts = (TakesScreenshot)driver; //TakesScreenshot To allow Selenium to capture screenshots of the browser //bcz by deafault driver cannot take ss directly
		//step2
		File src = ts.getScreenshotAs(OutputType.FILE); //captures the current browser view. The screenshot is stored in a temporary source file.
		//step3
		File dest = new File("C:\\Users\\sneha\\OneDrive\\Desktop\\screenshot.png");//i will give path and my ss store it in
		
		
		

	}

}
