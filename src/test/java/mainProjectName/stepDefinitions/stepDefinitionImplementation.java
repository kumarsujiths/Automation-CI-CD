package mainProjectName.stepDefinitions;

import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import mainProjectName.TestComponents.BaseTest;
import mainProjectName.pageObjects.CartPage;
import mainProjectName.pageObjects.CheckoutPage;
import mainProjectName.pageObjects.ConfirmationPage;
import mainProjectName.pageObjects.LandingPage;
import mainProjectName.pageObjects.ProductCatelogue;

public class stepDefinitionImplementation extends BaseTest{
	
	public LandingPage landingPage;
	public ProductCatelogue productCatalogue;
	public ConfirmationPage confimationPage;
	@Given("I landed on Ecommerse page")
	public void I_landed_on_Ecommerse_page() throws IOException
	{
		//code
		landingPage = launchApplication();
	}
	
	@Given ("^Logged in with username (.+) and password (.+)$")
	public void logged_in_with_username_and_password(String username, String password)
	{
		productCatalogue = landingPage.loginApplication(username,password);

	}
	
	@When ("^I add product (.+) to Cart$")
	public void i_add_product_to_cart(String product) throws InterruptedException
	{
		productCatalogue.addProductToCart(product);
	}
	
	@When ("^Checkout product (.+) and submit the order$")
	public void checkout_product_and_submit_the_order(String product)
	{
		CartPage cartPage = productCatalogue.goToCartPage();
		boolean match =cartPage.matchCartProducts(product);
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		confimationPage = checkoutPage.goToPlaceOrder();
	}
	
	@Then ("{string} message is displayed on Confirmation page")
	public void message_displayed_confirmationPage(String string)
	{
		String message = confimationPage.getSuccessMessage();
		Assert.assertTrue(message.equalsIgnoreCase(string));
		driver.close();
	}
	
	@Then ("{string} message is displayed")
	public void something_message_is_displayed(String strArg1)
	{
		Assert.assertEquals(strArg1, landingPage.getLoginErrorMsg());
		driver.close();

	}
	

	
	
	

}
