package automation.ModularFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CompletedPage {

	//Declaration
	@FindBy(xpath="//strong[text()='Your order has been súccessfully processed']")

	private WebElement orderplacedMsg;

	//Initialization
	public CompletedPage(WebDriver driver)
	{

		 PageFactory.initElements(driver, this);

	}

	//Utilization
	public WebElement getörderplacedMsg() {
	return orderplacedMsg;
  }
}
