package automation.ModularFramework;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_BuyProduct_003_Test extends Basetest
{

@Test
public void buyProductMethod() throws EncryptedDocumentException, IOException
{
    BasePage bp = new BasePage(driver);
    bp.getElectronicstink().click();

    ElectronicsPage ep = new ElectronicsPage(driver);
    ep.getCellphonesLink().click();

    CellphonesPage cpp = new CellphonesPage(driver);
    cpp.getCellPhoneAddToCartButton().click();

    SoftAssert sa = new SoftAssert();
    sa.assertTrue(cpp.getProductAddedToCartMsg().isDisplayed(),"Product is not added to the cart");

    bp.getShoppingCartLink().click();

    ShoppingCartPage scp = new ShoppingCartPage(driver);
    scp.getSmartPhoneCartItem().click();
    scp.getTermsOfServicesCheckbox().click();
    scp.getCheckoutButton().click();

    String city = Flib.getWorkbookCellValue("buyproductcredsCity", 1, 0);
    String address1 = Flib.getWorkbookCellValue("buyproductcredsCity", 1, 1);
    String pincode = Flib.getNumericCellValueMethod("buyproductcredsCity", 1, 2);
    String contact = Flib.getNumericCellValueMethod("buyproductcredsCity", 1, 3);

    String phoneNO = contact + Flib.generateRandomNo();

    CheckoutPage cop = new CheckoutPage(driver);
    cop.buyProduct(city, address1, pincode, phoneNO);

    CompletedPage comp = new CompletedPage(driver);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    wait.until(ExpectedConditions.visibilityOf(comp.getOrderPlacedMsg()));

    sa.assertTrue(comp.getOrderPlacedMsg().isDisplayed(),"Order is not processed!!");

    sa.assertAll();
}
}



/*package automation.ModularFramework;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_BuyProduct_003_Test extends Basetest
{

	@Test
	public void buyProductMethod() throws EncryptedDocumentException, IOException
	{
		BasePage bp = new BasePage(driver);
		bp.getElectronicstink().click();
		
		ElectronicsPage ep = new ElectronicsPage(driver);
		ep.getCellphonesLink().click();
		
		CellphonesPage cpp = new CellphonesPage(driver); 
		cpp.getCellPhoneAddToCartButton().click();
		
		SoftAssert sa =  new SoftAssert();
		//sa.assertEquals(cpp.getProductAddedToCartMsg().isDisplayed(),false, "product is not added to the cart");
		sa.assertTrue(cpp.getProductAddedToCartMsg().isDisplayed(),"Product is not added to the cart");
		
		bp.getShoppingCartLink().click();
		
		ShoppingCartPage scp =  new ShoppingCartPage(driver);
		scp.getSmartPhoneCartItem().click();
		scp.getTermsOfServicesCheckbox().click();
		scp.getCheckoutButton().click();
		
		String city = Flib.getWorkbookCellValue("buyproductcredsCity", 1, 0);
		String address1= Flib.getWorkbookCellValue("buyproductcredsCity", 1, 1);

		String pincode = Flib.getNumericCellValueMethod("buyproductcredsCity", 1, 2);
		String contact = Flib.getNumericCellValueMethod("buyproductcredsCity", 1, 3);

		int rn = Flib.generateRandomNo();
		String phoneNO = contact+rn;

		CheckoutPage cop = new CheckoutPage(driver);
		cop.buyProduct(city, address1, pincode, phoneNO);

		CompletedPage comp = new CompletedPage(driver);
		sa.assertEquals(comp.getOrderPlacedMsg().isDisplayed(), true,"Order is not processed!!");
		


		sa.assertAll();
	}
}*/
