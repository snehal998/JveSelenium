package org.testPackage;

import org.genericLib.Basetest;
import org.pomRepository.BasePage;
import org.pomRepository.CellphonesPage;
import org.pomRepository.ElectronicsPage;
import org.pomRepository.ShoppingCartPage;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_RemoveProductFromCart_002_Test extends Basetest {

	@Test()
	public void removeProductFromCartMethod() throws InterruptedException {

	BasePage bp = new BasePage(driver); 
	bp.getElectronicstink().click();

	ElectronicsPage ep= new ElectronicsPage(driver);
	ep.getCellphonesLink().click();

	CellphonesPage cpp =new CellphonesPage(driver);
	cpp.getCellPhoneAddToCartButton().click();

	SoftAssert sa = new SoftAssert();
	sa.assertEquals(cpp.getProductAddedToCartMsg().isDisplayed(),true,"product is not added to the cart");

	bp.getShoppingCartLink().click();

	ShoppingCartPage scp = new ShoppingCartPage(driver);
	scp.removeSmartPhoneMethod();

	try 
	{ 
	    if(scp.getSmartPhoneCartItem().isDisplayed())
		{
          Reporter.log("Product is not removed from cart",true);
		}
     }
    catch(Exception e)
	{
	  Reporter.log("Product is removed from cart !!", true);
	}
    sa.assertAll();
	}
}
