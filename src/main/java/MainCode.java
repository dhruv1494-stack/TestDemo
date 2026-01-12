import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.*;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;



public class MainCode {



 	public static void main(String[] args) 	{



        String productName = "ZARA COAT 3"; // works for all products now

        ChromeOptions options = new ChromeOptions();
    	Map<String, Object> prefs = new HashMap<String, Object>();
    	prefs.put("credentials_enable_service", false);
    	prefs.put("password_manager_enabled", false);
    	Map<String, Object> profile = new HashMap<String, Object>();
    	profile.put("password_manager_leak_detection", false);
    	prefs.put("profile", profile);
    	options.setExperimentalOption("prefs", prefs);
    WebDriver driver = new ChromeDriver(options);	

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2)); // keep LOW

        driver.manage().window().maximize();



        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));



        driver.get("https://rahulshettyacademy.com/client");



        // Login

        driver.findElement(By.id("userEmail")).sendKeys("anshika@gmail.com");

        driver.findElement(By.id("userPassword")).sendKeys("Iamking@000");

        driver.findElement(By.id("login")).click();



        // Wait for product grid

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));



        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));



        WebElement product = products.stream()

                .filter(p -> p.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName))

                .findFirst()

                .orElseThrow(() -> new RuntimeException("Product not found"));



        // ✅ SEMANTIC locator (NO index)

        WebElement addToCartBtn = product.findElement(

                By.xpath(".//button[normalize-space()='Add To Cart']")

        );



        // Wait for true clickability

        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));

        addToCartBtn.click();



        // Wait for toast + spinner to disappear

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));



        // Go to cart safely

        WebElement cartBtn = wait.until(

                ExpectedConditions.elementToBeClickable(By.cssSelector("[routerlink*='cart']"))

        );

        cartBtn.click();



        // Validate cart

        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));

        boolean match = cartProducts.stream()

                .anyMatch(p -> p.getText().equalsIgnoreCase(productName));

        Assert.assertTrue(match);



        // Checkout

        WebElement checkoutBtn = wait.until(

                ExpectedConditions.elementToBeClickable(By.cssSelector(".totalRow button"))

        );

        checkoutBtn.click();



        // Country selection

        Actions actions = new Actions(driver);

        WebElement countryInput = driver.findElement(By.cssSelector("[placeholder='Select Country']"));

        actions.sendKeys(countryInput, "india").perform();



        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

        driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();



        // Place order

        driver.findElement(By.cssSelector(".action__submit")).click();



        String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();

        Assert.assertEquals(confirmMessage, "THANKYOU FOR THE ORDER.");



        driver.quit();

    }

}

