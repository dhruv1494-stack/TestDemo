package POMs;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.Abstract;



	public class CartPage extends Abstract{
		WebDriver driver;
			public CartPage(WebDriver driver) {
				super(driver);
				this.driver=driver;
				PageFactory.initElements(driver, this);	
				
			}
		@FindBy(css=".cartSection h3")
		List<WebElement> cartproducts;
		
		@FindBy(css=".totalRow button")
		WebElement checkoutbtn;
		By checkoutbtnby=By.cssSelector(".totalRow button");
		
		public List<WebElement> cartList()
		{
			
			return cartproducts;
		}
		
		
		public Boolean validateProduct(String productName) 
		{
		Boolean match= cartList().stream().anyMatch(p -> p.getText().equalsIgnoreCase(productName));	
		return match;
		}

		public Checkout goToCheckOut() {
			   waitUntilClickable(checkoutbtnby);		    	    
			     checkoutbtn.click();
			     Checkout checkOut=new Checkout(driver);
			     return checkOut;			
		}


		}
		
	


