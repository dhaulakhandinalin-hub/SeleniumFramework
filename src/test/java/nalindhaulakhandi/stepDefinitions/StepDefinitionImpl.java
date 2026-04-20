package nalindhaulakhandi.stepDefinitions;

import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import nalindhaulakhandi.TestComponents.BaseTest;
import nalindhaulakhandi.pageobjects.CartPage;
import nalindhaulakhandi.pageobjects.CheckoutPage;
import nalindhaulakhandi.pageobjects.ConfirmationPage;
import nalindhaulakhandi.pageobjects.LandingPage;
import nalindhaulakhandi.pageobjects.ProductCatalogue;

public class StepDefinitionImpl extends BaseTest {
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
    public ConfirmationPage confirmationPage;
	
	@Given("I landed on Ecommerce page")	
	public void i_landed_on_ecommerce_page() throws IOException {
		landingPage=launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_with_username_and_password(String username,String password) 
	{
		productCatalogue=landingPage.loginApplication(username,password);	
		
	}
	
	@When("^I add (.+) to cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException {
		productCatalogue.addProductToCart(productName);
	}
	
	//And Checkout <productName> and submit the order
	@And("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) throws InterruptedException {
		CartPage cartPage=productCatalogue.goToCartPage();
		Boolean match=cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutPage=cartPage.goToCheckout();
		checkoutPage.selectCountry("India");
		confirmationPage =checkoutPage.submitOrder();
	}
	
	
	@Then("{string} is displayed on confirmation page")
	public void is_displayed_on_confirmation_page(String string) {
		String confirmMessage=confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		driver.close();
	}
	
	@Then("{string} message is displayed")
	public void error_message_is_displayed(String string) {
		String errorMessage=landingPage.getErrorMessage();
		Assert.assertEquals(string, errorMessage);
		driver.close();
	}

}
