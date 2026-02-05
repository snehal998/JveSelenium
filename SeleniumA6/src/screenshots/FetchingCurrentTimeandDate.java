package screenshots;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class FetchingCurrentTimeandDate {

	public static void main(String[] args) throws IOException {
		//it is write for WebPage screenshot with date and time 
		
		LocalDateTime ldt = LocalDateTime.now(); //now() static method
		String timestamp = ldt.toString().replace(':', '-'); //override toString method
		//System.out.println("timestamp"); //it gives data and time only without screenshot
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.yamaha-motor-india.com/");
	
		//step1
		TakesScreenshot ts = (TakesScreenshot)driver;
		//step2
		File src = ts.getScreenshotAs(OutputType.FILE);
		//step3
		//File dest = new File("C:\\Users\\sneha\\OneDrive\\Desktop\\screenshot"+timestamp+".png"); //to store the decstop folder
		File dest = new File("./Errorshots/screenshot"+timestamp+".png"); // to store the screenshot of Errorshots file
		FileHandler.copy(src, dest);
		
		
         
	}
	

}

//Ncircle tech