package mainProjectName.Tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import mainProjectName.TestComponents.BaseTest;
import mainProjectName.pageObjects.CartPage;
import mainProjectName.pageObjects.ProductCatelogue;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"ErrorHandling"}, retryAnalyzer=mainProjectName.TestComponents.Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException{
		
		//Validate error message on login
		landingPage.loginApplication("shlok@example.com", "Shlok181");
		
		Assert.assertEquals("Incorrect email or password.", landingPage.getLoginErrorMsg());
		
	}
	
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException{
		
		String productname = "ZARA COAT 3";
		ProductCatelogue productCatalogue = landingPage.loginApplication("shlok@example.com", "Shlok1818");
		
		productCatalogue.addProductToCart(productname);
		CartPage cartPage = productCatalogue.goToCartPage();
		
		boolean match =cartPage.matchCartProducts("ZARA COAT 333");
		Assert.assertFalse(match);

	}

}
