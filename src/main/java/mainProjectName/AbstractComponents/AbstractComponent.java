package mainProjectName.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import mainProjectName.pageObjects.CartPage;
import mainProjectName.pageObjects.OrdersPage;

public class AbstractComponent {
	
	WebDriver driver;
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cart_button;	
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement orders_header;
	
	
	public AbstractComponent(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public OrdersPage goToOrdersPage()
	{
		orders_header.click();
		return new OrdersPage(driver);
	}
	
	public CartPage goToCartPage()
	{
		cart_button.click();
		return new CartPage(driver);
	}

	public void waitForElementToAppear(By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findBy));
	}
	
	public void waitForWebElementToAppear(WebElement findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	
	public void waitForElementToDisappear(WebElement element) throws InterruptedException
	{
		Thread.sleep(2000);
//		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		 wait.until(ExpectedConditions.invisibilityOf(element));
	}
	
	

}
