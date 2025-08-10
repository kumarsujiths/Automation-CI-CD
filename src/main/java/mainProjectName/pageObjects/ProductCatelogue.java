package mainProjectName.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import mainProjectName.AbstractComponents.AbstractComponent;

public class ProductCatelogue extends AbstractComponent {
	
	WebDriver driver;
	
	public ProductCatelogue(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this); // This step will invoke the finding of elements as its part of constructor when object is created
	}
	
	
	// List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	//Using Page Factory above can be written as 
	
	@FindBy(css=".mb-3")
	List<WebElement> products; // here we are not defining the driver, so a method is invoked in constructor
	
	@FindBy(css=".ng-animating")
	WebElement loading_anime;

	
	
	By productBy = By.cssSelector(".mb-3");
	By addToCartBy = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
		

	public List<WebElement> getProductList()
	{
		waitForElementToAppear(productBy);
		return products;
	}
	
	public WebElement getProductByName(String productname)
	{
		WebElement prod = getProductList().stream().
				filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);
		return prod;
	}
	
	public void addProductToCart(String productname) throws InterruptedException
	{
		//prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		//Scope of search is within the prod not with  driver, cannot create page factory
		//Send as By by storing in an element
		WebElement prod = getProductByName(productname);
		prod.findElement(addToCartBy).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(loading_anime);
	}
	

}
