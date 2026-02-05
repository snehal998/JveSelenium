package automation.ModularFramework;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_AddToCart_001_Test extends Basetest{

	@Test()
	public void addToCartMethod() {

	BasePage bp = new BasePage(driver);
    bp.getElectronicstink().click();
    
	ElectronicsPage ep = new ElectronicsPage(driver);
	ep.getCellphonesLink().click();

	CellphonesPage cpp = new CellphonesPage(driver); 
	cpp.getCellPhoneAddToCartButton().click();

	SoftAssert sa = new SoftAssert();
	sa.assertEquals(cpp.getProductAddedToCartMsg().isDisplayed(), true, "Product is not added to cart !!"); 

	sa.assertAll();
}
}
