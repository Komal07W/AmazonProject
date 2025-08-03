package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import utility.CommonUtility;


public class ProductSortFilterPage 
{	
	@FindBy (xpath = "//span[@class='a-dropdown-container']")
	private WebElement sortProductDropDown;
	
	@FindBy (xpath = "//div[@class='a-popover-wrapper']")
	private List<WebElement> verifySortProductDropDown;
	
	@FindBy (xpath = "//a[text()='Price: Low to High']")
	private WebElement sortOption1;
	
	@FindBy (xpath = "//a[text()='Price: High to Low']")
	private WebElement sortOption2;
	
	@FindBy (xpath = "//a[text()='Best Sellers']")
	private WebElement sortOption3;
	
	@FindBy (xpath = "(//div[@class='colorsprite aok-float-left'])[8]")
	private WebElement colorOfProduct;
	
	@FindBy (id = "p_36/range-slider_slider-item_lower-bound-slider")
	private WebElement startPriceSlider;
	
	@FindBy (id = "p_36/range-slider_slider-item_upper-bound-slider")
	private WebElement endPriceSlider;
	
	private JavascriptExecutor js;
	private Wait<WebDriver> wait;
	SoftAssert s ;
	
	public ProductSortFilterPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		js = (JavascriptExecutor) driver;
		wait = new WebDriverWait(driver,Duration.ofMillis(7000));
	}
	
	public void sortProduct()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(sortProductDropDown));
			//sortProductDropDown.click();
			CommonUtility.clickOnElement(sortProductDropDown);
			System.out.println("Clicked on Sort Product Drop Down");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to click on Sort Product Drop Down");
			e.printStackTrace();
		}
	}
	
	public void verifySortProductDropDown()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(verifySortProductDropDown));
			Assert.assertTrue(!verifySortProductDropDown.isEmpty());
			System.out.println("Verified that all Dropdown list is displayed");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to verify dropdown list");
			e.printStackTrace();
		}	
			
	}
	public void sortProductByOption1() throws InterruptedException
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(sortOption1));
			//sortOption1.click();
			//Thread.sleep(2000);
			CommonUtility.clickOnElement(sortOption1);
			System.out.println("Clicked on 1st option from dropdown");
			System.out.println("Selected Option Text is : "+sortProductDropDown.getText());
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to click on option from dropdown");
			e.printStackTrace();
		}
	}
	
	public void verifySortProductByOption1()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(sortProductDropDown));
			s = new SoftAssert();
			s.assertTrue(sortProductDropDown.getText().trim().endsWith("Sort by:Price: Low to High"));
			System.out.println("Verified that selected option is displayed");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to verify that selected option is displayed");
			e.printStackTrace();
		}
	}
	
	public void sortProductByOption2() throws InterruptedException
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(sortOption2));
			//sortOption2.click();
			//Thread.sleep(2000);
			CommonUtility.clickOnElement(sortOption2);
			System.out.println("Clicked on 2nd option from dropdown");
			System.out.println("Selected Option Text is : "+sortProductDropDown.getText());
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to click on option from dropdown");
			e.printStackTrace();
		}
	}
	
	public void verifySortProductByOption2()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(sortProductDropDown));
			s = new SoftAssert();
			s.assertTrue(sortProductDropDown.getText().trim().endsWith("Sort by:Price: High to Low"));
			System.out.println("Verified that selected option is displayed");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to verify that selected option is displayed");
			e.printStackTrace();
		}
	}
	
	public void sortProductByOption3() throws InterruptedException
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(sortOption3));
			//sortOption3.click();
			//Thread.sleep(2000);
			CommonUtility.clickOnElement(sortOption3);
			System.out.println("Clicked on 3rd option from dropdown");
			System.out.println("Selected Option Text is : "+sortProductDropDown.getText());
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to click on option from dropdown");
			e.printStackTrace();
		}
	}
	
	public void verifySortProductByOption3()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(sortProductDropDown));
			s = new SoftAssert();
			s.assertTrue(sortProductDropDown.getText().trim().endsWith("Sort by:Best Sellers"));
			System.out.println("Verified that selected option is displayed");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to verify that selected option is displayed");
			e.printStackTrace();
		}
	}
	
	public void colourOfProduct()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(colorOfProduct));
			//colorOfProduct.click();
			//Thread.sleep(2000);
			CommonUtility.clickOnElement(colorOfProduct);
			System.out.println("Clicked on color");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to click on colour");
			e.printStackTrace();
		}
	}
	
	public void priceOfProduct()
	{
		try
		{
			js.executeScript("arguments[0].value='50'", startPriceSlider);
			js.executeScript("arguments[0].value='150'", endPriceSlider);
			System.out.println("Product Price is Selected");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to select price from slider");
			e.printStackTrace();
		}
	}	
}
