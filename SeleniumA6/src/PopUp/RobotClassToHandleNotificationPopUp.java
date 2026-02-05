package PopUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;	

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RobotClassToHandleNotificationPopUp {

	public static void main(String[] args) throws AWTException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(3000);
		
		Robot robot = new Robot(); //robot class handle - keybord only
		robot.keyPress(KeyEvent.VK_TAB); //VK_TAB Virtual Key Tab its used when we dont want to used keys manually
		robot.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(5000);
		
		robot.keyPress(KeyEvent.VK_TAB); 
		robot.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(5000);
		
		robot.keyPress(KeyEvent.VK_TAB); 
		robot.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(5000);
		
		robot.keyPress(KeyEvent.VK_TAB); 
		robot.keyRelease(KeyEvent.VK_TAB);
		
	}

}
