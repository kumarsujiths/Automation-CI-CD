package mainProjectName.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrdersPage extends CartPage {
	
	WebDriver driver;

	public OrdersPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
	}
	
	@FindBy(css="tr td:nth-child(3)")
	private List<WebElement> orderNames;
	
	public boolean VerifyOrderDisplay(String productname)
	{
		boolean match = orderNames.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productname));
		return match;
	}

}
