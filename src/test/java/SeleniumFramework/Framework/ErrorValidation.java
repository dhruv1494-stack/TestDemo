package SeleniumFramework.Framework;

import java.io.IOException;
import java.sql.Driver;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.AddHasLaunchApp;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.internal.BaseTestMethod;

import POMs.CartPage;
import POMs.Checkout;
import POMs.Login;
import POMs.ProductCatalogue;
import POMs.Summary;

public class ErrorValidation extends Basetest1 {
	
	
	@Test
	public void submitOrder() throws IOException {

		ProductCatalogue prodcat = login.launchApp("dhruv.anand34@gmail.com", "Mi8179");//Wrongpassword
		Assert.assertEquals("Incorrect Email or Password",login.errorMsg());
	}

	
	@Test
	public void productErrorValidation() throws IOException {
		String productName = "ZARA COAT 3";

		ProductCatalogue prodcat = login.launchApp("dhruv.anand34@gmail.com", "Mie@248179");
		List<WebElement> products = prodcat.getList();
		prodcat.goTocart();
		CartPage cart = prodcat.addTocart(productName);
		Boolean match = cart.validateProduct(productName);
		Assert.assertTrue(match);
	

	}

}
	
	

