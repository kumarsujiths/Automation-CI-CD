package mainProjectName.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mainProjectName.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this); // This step will invoke the finding of elements as its part of constructor when object is created
	}
	
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	//Using Page Factory above can be written as 
	
	@FindBy(id="userEmail")
	WebElement userEmail; // here we are not defining the driver, so a method is invoked in constructor
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement login_submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMsg;
	
	public ProductCatelogue loginApplication(String email, String pwd)
	{
		userEmail.sendKeys(email);
		password.sendKeys(pwd);
		waitForWebElementToAppear(login_submit);
		login_submit.click();
		
		return new ProductCatelogue(driver);
		
	}
	
	public String getLoginErrorMsg()
	{
		waitForWebElementToAppear(errorMsg);
		return errorMsg.getText();
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client/");
		
		
	}

}
