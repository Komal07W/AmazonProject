package core;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import config.ConfigReader;
import config.EnvironmentConfig;

public class DriverFactory 
{
	public static WebDriver driver;
	public static EnvironmentConfig envConfig;
	
	public void setUp()
	{
		envConfig = ConfigReader.getActiveEnvironment();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String baseUrl = envConfig.getBaseURL();
		driver.get(baseUrl);
	}
	
	public void tearDown()
	{
		if(driver != null)
		{
			driver.quit();
		}
	}
}
