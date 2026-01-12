package POMs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.Abstract;

public class Summary extends Abstract {

		WebDriver driver;
		public Summary (WebDriver driver)
		{
			super(driver);
			this.driver=driver;
					PageFactory.initElements(driver, this);		
			}
				
		
		@FindBy(css=".hero-primary")
		WebElement msg;
		public String checkconfirmMsg()
		{
			String confirm=msg.getText();
			       
					return confirm;
		}
		
		
	}


