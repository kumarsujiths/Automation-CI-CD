package mainProjectName.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import mainProjectName.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this); // This step will invoke the finding of elements as its part of constructor when object is created
	}
	
		
	/*
	 * boolean match = cart_prods.stream().anyMatch(cartProduct ->
	 * cartProduct.getText().equalsIgnoreCase(productname));
	 * 
	 * driver.findElement(By.cssSelector(".totalRow button")).click();
	 * 
	 */
	
	@FindBy(css=".totalRow button")
	WebElement checkOutEle;
	
	@FindBy(css=".cartSection h3")
	List<WebElement> productsTitles;
	
	public boolean matchCartProducts(String productname)
	{
		boolean match = productsTitles.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productname));
		return match;
	}
	
	public CheckoutPage goToCheckout()
	{
		checkOutEle.click();
		return new CheckoutPage(driver);
	}
	

}
