package POMs;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Abstract.Abstract;

public class ProductCatalogue extends Abstract {
WebDriver driver;


	


@FindBy(css=".mb-3")
List<WebElement> list;

By productsby=By.cssSelector(".mb-3");
By addtoCartby=By.xpath(".//button[normalize-space()='Add To Cart']");
By  productby =  By.cssSelector("b");
By toastby=  By.id("toast-container");
By animeby=   By.cssSelector(".ng-animating");	
By cartbtnby =By.cssSelector("[routerlink*='cart']");	
		
		
public ProductCatalogue(WebDriver driver) {
	super(driver);
	this.driver=driver;
PageFactory.initElements(driver, this);}

public List<WebElement> getList()
{
	waitUntilVisible(productsby);
	return list;
}

public WebElement getProductbyname(String  productName) {

	 WebElement product = getList().stream()
                 .filter(p -> p.findElement(productby).getText().equalsIgnoreCase(productName))
	            .findFirst().orElseThrow(() -> new RuntimeException("Product not found"));
       return product;         
}

public CartPage addTocart(String productName)

{
	waitUntilClickable(addtoCartby);
	WebElement prod = getProductbyname(productName);
			prod.findElement(addtoCartby).click();
			waitUntilVisible(toastby);
			waitUntilVisible(animeby);
			CartPage cart=new CartPage(driver);
			return cart;
       }

	
	}


