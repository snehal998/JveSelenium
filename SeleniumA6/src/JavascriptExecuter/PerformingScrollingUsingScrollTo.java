package JavascriptExecuter;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class PerformingScrollingUsingScrollTo {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("");

	}

}
