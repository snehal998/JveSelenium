package automation.BatchExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Jawa {

	@Test
	public void launching42Bobber() //non static method
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.jawayezdimotorcycles.com/");
		Reporter.log("Launched 42 Bobber", true);
	}

	@Test
	public void launchingPerak() //non static method
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.jawayezdimotorcycles.com/pages/jawa");
		Reporter.log("Launched 42 Perak", true);
	}
}
//create backage->create 3 class-> select only class not package->right click->convert testNG->change location namw->/SeleniumA6/testng.xml->
//like /SeleniumA6/BatchExecution.xml->and batchExection file create and then->right click-> run as testNG

//if we want to execute parrarly then open batchExecution file and add parallel="Methods" -> so it will run 4 methods
//but if we give parallel="Classes" then it will run 3 classes
//but it is not used in companys there used Distribution execution


