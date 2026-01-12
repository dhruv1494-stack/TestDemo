package Abstract;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Abstract {

	WebDriver driver;

public Abstract(WebDriver driver) {

	this.driver=driver;
PageFactory.initElements(driver, this);
	
		
	
}

@FindBy(css="[routerlink*='cart']")
WebElement cartbtn;
By cartbtnby=By.cssSelector("[routerlink*='cart']");

public void waitUntilClickable(By visibleby) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));	
	wait.until(ExpectedConditions.elementToBeClickable(visibleby));
	
}

public void waitUntilVisible(By visibleby) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));	
	wait.until(ExpectedConditions.visibilityOfElementLocated(visibleby));
	
}
	

public void waitUntilInVisible(By invisibleby) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));	
	wait.until(ExpectedConditions.invisibilityOfElementLocated(invisibleby));
}
public void goTocart()
{
	
waitUntilClickable(cartbtnby);
	cartbtn.click();;

}

public void WaittoVisible(WebElement elementWait)
{
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));	
wait.until(ExpectedConditions.visibilityOf(elementWait));
	}

}
	

