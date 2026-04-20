package nalindhaulakhandi.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import nalindhaulakhandi.TestComponents.BaseTest;
import nalindhaulakhandi.pageobjects.CartPage;
import nalindhaulakhandi.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"ErrorHandling"},retryAnalyzer=nalindhaulakhandi.TestComponents.Retry.class)
	public void loginErrorValidation() throws InterruptedException, IOException {

		landingPage.loginApplication("dhaulakhandinalin@gmail.com", "Welcome@0713KDJ");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		

	}
	
	
	@Test
	public void ProductErrorValidation() throws InterruptedException, IOException {

		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue=landingPage.loginApplication("nalindhaulakhandi@outlook.com", "Welcome@2026");
		productCatalogue.addProductToCart(productName);
		CartPage cartPage=productCatalogue.goToCartPage();
		Boolean match=cartPage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);//testGIT
		
	
	}

}
