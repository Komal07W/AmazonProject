package utility;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import core.DriverFactory;

public class CommonUtility extends DriverFactory
{
	private static Wait<WebDriver> wait;
	
	static
	{
		wait = new WebDriverWait(driver, Duration.ofMillis(6000));
	}
	
	public static void clickOnElement(WebElement ele)
	{
		wait.until(ExpectedConditions.visibilityOf(ele));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		
		try
		{
			ele.click();
		}
		
		catch(Exception e)
		{
			try
			{
				Actions a = new Actions(driver);
				a.moveToElement(ele).click().build().perform();
			}
			
			catch(Exception er)
			{
				JavascriptExecutor r = (JavascriptExecutor)driver;
				r.executeScript("arguments[0].click();", ele);
			}
		}
	}
}
