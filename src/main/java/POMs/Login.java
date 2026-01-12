package POMs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.Abstract;

public class Login extends Abstract {

	WebDriver driver;
	public Login (WebDriver driver)
	{
		super(driver);
		this.driver=driver;
PageFactory.initElements(driver, this);
		
			
		}
				
		@FindBy(id="userEmail")
		WebElement usermail;
		@FindBy(id="userPassword")
		WebElement userpasssword;
		@FindBy(id="login")
		WebElement loginbtn;
		@FindBy(css="[class*='flyInOut']")
		WebElement errorMsg;

	public void goTo()
	{
		driver.manage().window().maximize();	

		driver.get("https://rahulshettyacademy.com/client");
	}
		public ProductCatalogue launchApp(String Email,String password) {
			
			usermail.sendKeys(Email);
			userpasssword.sendKeys(password);
			loginbtn.click();
			ProductCatalogue productcat=new ProductCatalogue(driver);
			return productcat;
			}
		
		public String errorMsg()
		{
			WaittoVisible(errorMsg);
			
			return errorMsg.getText();
		}

		
}
