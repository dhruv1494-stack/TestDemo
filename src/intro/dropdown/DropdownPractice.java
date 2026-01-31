package intro.dropdown;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class DropdownPractice {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		/*driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency")).click();
		Thread.sleep(2000);*/
		/*driver.findElement(By.cssSelector("option[value='USD']")).click();*/
		Thread.sleep(2000);

		for(int i=0;i<3;i++) {
			driver.findElement(By.id("hrefIncAdt")).click();

		}
		driver.findElement(By.id("btnclosepaxoption")).click();
	
		Thread.sleep(2000);

		Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(),"4 Adult");
			
		
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.linkText("Bengaluru (BLR)")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();
		
		
		
		
		
		
		
		
		
		
		
}
}