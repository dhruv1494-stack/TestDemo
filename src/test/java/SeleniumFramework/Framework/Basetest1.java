package SeleniumFramework.Framework;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import POMs.Login;

public class Basetest1 {
	public Login login;
	public WebDriver driver;
	public WebDriver intializeDriver() throws IOException
	{
		Properties prop=new Properties();
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\Resources.properties");
		prop.load(fis);
		String browserName=prop.getProperty("broser");
		
		if (browserName.equalsIgnoreCase("chrome"))
		{
			ChromeOptions options = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<String, Object>();
			prefs.put("credentials_enable_service", false);
			prefs.put("password_manager_enabled", false);
			Map<String, Object> profile = new HashMap<String, Object>();
			profile.put("password_manager_leak_detection", false);
			prefs.put("profile", profile);
			options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(options);	
		}
		else if (browserName.equalsIgnoreCase("chrome"))
		{
			FirefoxOptions options = new FirefoxOptions();
			Map<String, Object> prefs = new HashMap<String, Object>();
			prefs.put("credentials_enable_service", false);
			prefs.put("password_manager_enabled", false);
			Map<String, Object> profile = new HashMap<String, Object>();
			profile.put("password_manager_leak_detection", false);
			prefs.put("profile", profile);
			//options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new FirefoxDriver(options);		
		}	
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
}
	
	@BeforeMethod
	public Login LaunchApp() throws IOException
	{
		driver=intializeDriver();
	 Login login = new Login(driver);
		login.goTo();
		return login;
		
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	}


