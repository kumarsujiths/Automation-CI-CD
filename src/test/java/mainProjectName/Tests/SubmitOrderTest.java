package mainProjectName.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import mainProjectName.TestComponents.BaseTest;
import mainProjectName.pageObjects.CartPage;
import mainProjectName.pageObjects.CheckoutPage;
import mainProjectName.pageObjects.ConfirmationPage;
import mainProjectName.pageObjects.OrdersPage;
import mainProjectName.pageObjects.ProductCatelogue;

public class SubmitOrderTest extends BaseTest {
	
	String productname = "ZARA COAT 3";

	@Test(dataProvider="getData", groups="ProductOrders")
	public void SubmitOrder(HashMap<String,String> input) throws IOException, InterruptedException{
		
		
		String country="India";
		
		ProductCatelogue productCatalogue = landingPage.loginApplication(input.get("email"),input.get("password"));
		
		productCatalogue.addProductToCart(input.get("productname"));
		CartPage cartPage = productCatalogue.goToCartPage();
		
		boolean match =cartPage.matchCartProducts(input.get("productname"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry(country);
		ConfirmationPage orgerPage = checkoutPage.goToPlaceOrder();
		String message = orgerPage.getSuccessMessage();
		Assert.assertTrue(message.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
	}
	
	//Verify the order that is placed
	
	@Test(dependsOnMethods = {"SubmitOrder"})
	public void OrderHistory()
	{
		ProductCatelogue productCatalogue = landingPage.loginApplication("shlok@example.com", "Shlok1818");
		OrdersPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay(productname));		
	}
	
//	@DataProvider
//	public Object[][] getData()
//	{
//		
//		return new Object[][] {{"shlok@example.com","Shlok1818","ZARA COAT 3"},{"shlok@example.com","Shlok1818","ADIDAS ORIGINAL"}};
//		
//	}
//	
	//Sending Hashmap to methods - Parametarization
//	@DataProvider
//	public Object[][] getData()
//	{
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email", "shlok@example.com");
//		map.put("password", "Shlok1818");
//		map.put("productname", "ZARA COAT 3");
//		
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("email", "shlok@example.com");
//		map1.put("password", "Shlok1818");
//		map1.put("productname", "ADIDAS ORIGINAL");
//		
//		
//		return new Object[][] {{map},{map1}};	
//	}
	
	// Fetching data from json 
	@DataProvider
	public Object[][] getData() throws IOException
	{
		//Moving JsconReader method to Base test so that no need to create object and run it.. 
		
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\mainProjectName\\data\\ProductOrderData.json");
		
		return new Object[][] {{data.get(0)},{data.get(1)}};
		
	}

}
