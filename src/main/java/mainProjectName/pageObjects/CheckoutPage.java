package mainProjectName.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mainProjectName.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	
	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement selectCountryEle;
	
	@FindBy(css=".ta-item:nth-of-type(2)")
	WebElement indiaCountryEle;
	
	@FindBy(css=".action__submit")
	WebElement submitOrder;
	
	By load_autosuggest = By.cssSelector(".ta-results");
		
	
	public void selectCountry(String country)
	{
		Actions a = new Actions(driver);
		a.sendKeys(selectCountryEle ,country).build().perform();
		waitForElementToAppear(load_autosuggest);
		indiaCountryEle.click();
	}
	
	public ConfirmationPage goToPlaceOrder()
	{
		submitOrder.click();
		return new ConfirmationPage(driver);
	}

	

}
