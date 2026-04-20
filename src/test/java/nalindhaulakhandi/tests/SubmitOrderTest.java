package nalindhaulakhandi.tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import nalindhaulakhandi.TestComponents.BaseTest;
import nalindhaulakhandi.pageobjects.CartPage;
import nalindhaulakhandi.pageobjects.CheckoutPage;
import nalindhaulakhandi.pageobjects.ConfirmationPage;
import nalindhaulakhandi.pageobjects.OrderPage;
import nalindhaulakhandi.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {

	String productName = "ZARA COAT 3";
	
	@Test(dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException {
		ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("email"), input.get("password"));
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage=productCatalogue.goToCartPage();
		Boolean match=cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage=cartPage.goToCheckout();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage =checkoutPage.submitOrder();
		String confirmMessage=confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest() throws InterruptedException, IOException {
		
		ProductCatalogue productCatalogue=landingPage.loginApplication("dhaulakhandinalin@gmail.com", "Welcome@0713");
		OrderPage ordersPage=productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));
	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{

		List<HashMap<String,String>>data =getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\nalindhaulakhandi\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
}

/*@DataProvider
public Object[][] getData()
{
	return new Object[][] {{"dhaulakhandinalin@gmail.com","Welcome@0713","ZARA COAT 3"},{"nalindhaulakhandi@outlook.com","Welcome@2026","ADIDAS ORIGINAL"}};
}
*/

/*HashMap<String,String> map=new HashMap<String,String>();
map.put("email", "dhaulakhandinalin@gmail.com");
map.put("password", "Welcome@0713");
map.put(productName, "ZARA COAT 3");

HashMap<String,String> map1=new HashMap<String,String>();
map1.put("email", "nalindhaulakhandi@outlook.com");
map1.put("password", "Welcome@2026");
map1.put(productName, "ADIDAS ORIGINAL");
return new Object[][] {{map},{map1}};*/
