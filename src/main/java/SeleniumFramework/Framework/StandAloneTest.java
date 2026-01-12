package SeleniumFramework.Framework;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import POMs.CartPage;
import POMs.Checkout;
import POMs.Login;
import POMs.ProductCatalogue;
import POMs.Summary;

public class StandAloneTest {
	 	public static void main(String[] args) 	{
	String productName = "ZARA COAT 3";	
	ChromeOptions options = new ChromeOptions();
	Map<String, Object> prefs = new HashMap<String, Object>();
	prefs.put("credentials_enable_service", false);
	prefs.put("password_manager_enabled", false);
	Map<String, Object> profile = new HashMap<String, Object>();
	profile.put("password_manager_leak_detection", false);
	prefs.put("profile", profile);
	options.setExperimentalOption("prefs", prefs);
WebDriver driver = new ChromeDriver(options);	

	Login login = new Login(driver);
	login.goTo();
ProductCatalogue prodcat=
login.launchApp("dhruv.anand34@gmail.com", "Mie@248179");
List<WebElement>products=prodcat.getList();
prodcat.goTocart();
CartPage cart=prodcat.addTocart(productName);
Boolean match=cart.validateProduct(productName);
Assert.assertTrue(match);
Checkout check= cart.goToCheckOut();
check.selectCountry();
Summary smry=check.submit();
String confirm=smry.checkconfirmMsg();
Assert.assertEquals(confirm, "THANKYOU FOR THE ORDER.");
driver.quit();

    }

}

