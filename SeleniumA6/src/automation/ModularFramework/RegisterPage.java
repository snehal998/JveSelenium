package automation.ModularFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

	// Declaration

	@FindBy(id ="gender-male") private WebElement maleRadioButton;
	@FindBy(id ="gender-female") private WebElement femaleRadioButton;
	@FindBy(id ="FirstName") private WebElement firstNameTB;
	@FindBy(id ="LastName") private WebElement lastName;
    @FindBy(id ="Email") private WebElement emailTB; 
    @FindBy(id ="Password") private WebElement passwordTB;
    @FindBy(id ="Confirm Password") private WebElement confirmPasswordTB;
	@FindBy(id ="register-button") private WebElement registerButtton;

	// Initialization
    public RegisterPage(WebDriver driver)
    {
    	PageFactory.initElements(driver, this);
    }

    //Utilization
	public WebElement getMaleRadioButton() {
		return maleRadioButton;
	}

	public WebElement getFemaleRadioButton() {
		return femaleRadioButton;
	}

	public WebElement getFirstNameTB() {
		return firstNameTB;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getEmailTB() {
		return emailTB;
	}

	public WebElement getPasswordTB() {
		return passwordTB;
	}

	public WebElement getConfirmPasswordTB() {
		return confirmPasswordTB;
	}

	public WebElement getRegisterButtton() {
		return registerButtton;
	}
    
    
}
