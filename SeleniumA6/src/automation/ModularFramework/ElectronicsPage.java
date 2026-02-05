package automation.ModularFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ElectronicsPage {

	// Declaration 
	@FindBy(partialLinkText ="Cell phones") private WebElement cellphonesLink; 
	@FindBy(partialLinkText ="Camera, photo") private WebElement cameraPhotolink;

	// Initialization
	public ElectronicsPage(WebDriver driver) 
	{
       PageFactory.initElements(driver, this);
	}

	//Utilization
	public WebElement getCellphonesLink() {
		return cellphonesLink;
	}

	public WebElement getCameraPhotolink() {
		return cameraPhotolink;
	}
	
}
