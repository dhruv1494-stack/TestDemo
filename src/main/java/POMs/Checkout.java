package POMs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Abstract.Abstract;

public class Checkout extends Abstract{
	
	WebDriver driver;
	
	public Checkout(WebDriver driver) 
	{
super(driver);
this.driver=driver;
		PageFactory.initElements(driver, this);	
		
	}
	@FindBy(css="[placeholder='Select Country']")	
	WebElement countryInput;	
	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")	
	WebElement reqCountry;
	@FindBy(css=".action__submit")
	WebElement submit;
	By resultBy=By.cssSelector(".ta-results");

	
	public void selectCountry()
	{
		Actions actions = new Actions(driver);
		actions.sendKeys(countryInput, "india").build().perform();
       waitUntilVisible(resultBy); 
reqCountry.click();
	}
		
		public Summary submit()

		{
			submit.click();
			Summary smry=new Summary(driver);
			return smry;
		}
	}



