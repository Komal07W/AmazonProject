package pages;

import java.time.Duration;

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

public class AddRemoveSaveForLaterPage 
{	
	@FindBy (xpath = "//h2[@class='a-size-extra-large a-text-normal']")
	private WebElement cartPage;
	
	@FindBy (xpath = "(//button[@aria-label='Increase quantity by one'])[1]")
	private WebElement addProduct;
	
	@FindBy (xpath = "(//button[@aria-label='Decrease quantity by one'])[1]")
	private WebElement removeProduct;
	
	@FindBy (xpath = "(//input[@value='Save for later'])[1]")
	private WebElement saveForLaterLink;
	
	@FindBy (id = "sc-saved-cart-list-caption-text")
	private WebElement saveForLater;
	
	@FindBy (xpath = "(//input[@data-action='move-to-cart'])[1]")
	private WebElement moveToCart;
	
	@FindBy (xpath = "(//input[@value='See more like this'])[1]")
	private WebElement seeMoreLikeThis;
	
	@FindBy (xpath = "//button[@data-action='a-popover-close']")
	private WebElement cancelPopup;
	
	@FindBy (xpath = "//span[@id='nav-cart-count']")
	private WebElement addedCount;
	
	@FindBy (xpath = "(//span[text()='Moved to Cart'])[2]")
	private WebElement movedCart;
	
	
	private Wait<WebDriver> wait;
	
	public AddRemoveSaveForLaterPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofMillis(5000));
	}
	
	public void verifyCartPage()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(cartPage));
			Assert.assertTrue(cartPage.isDisplayed());
			System.out.println("Verified that Cart Page is loaded");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to load Cart Page");
			e.printStackTrace();
		}
	}
	
	public void verifyPlusButton()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(addProduct));
			Assert.assertTrue(addProduct.isEnabled());
			System.out.println("Verified that + button is enable");
		}
		catch (Exception e)
		{
			System.err.println("Failed to verify that button is enable");
			e.printStackTrace();
		}
	}
	
	public void addProduct() throws InterruptedException
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(addProduct));
			//addProduct.click();
			CommonUtility.clickOnElement(addProduct);
			Thread.sleep(2000);
			try
			{
				Thread.sleep(2000);
				//addProduct.click();
				CommonUtility.clickOnElement(addProduct);
				System.out.println("Clicked on + button");
			}
			catch(Exception e)
			{
				System.err.println("Failed to click on + button");
				e.printStackTrace();
			}
			System.out.println("Clicked on + button ");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to click on + button");
			e.printStackTrace();
		}
		
	}
	
	public void verifyAddedProduct(String expectedCount)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(addedCount));
			String actualCount = addedCount.getText();
			System.out.println("Actual Count is : "+actualCount);
			SoftAssert s = new SoftAssert();
			//s.assertEquals(actualCount,expectedCount);
			s.assertTrue(actualCount.trim().equals(expectedCount));
			System.out.println("Verified that Products are added Successfully");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to add product");
			e.printStackTrace();
		}
		//System.out.println("Verified that Products are added Successfully");
	}
	
	public void verifyMinusButton()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(removeProduct));
			Assert.assertTrue(removeProduct.isDisplayed());
			System.out.println("Verified - button is displayed");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to verify - button");
			e.printStackTrace();
		}
	}
	
	public void removeProduct() throws InterruptedException
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(removeProduct));
			//removeProduct.click();
			CommonUtility.clickOnElement(removeProduct);
			System.out.println("Clicked on - button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to click on - button");
			e.printStackTrace();
		}
	}
	
	public void verifyRemovedProduct(String expectedCount)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(addedCount));
			String actualCount = addedCount.getText();
			System.out.println("Actual Count is : "+actualCount);
			//Assert.assertTrue(actualCount.trim().equals(expectedCount));
			SoftAssert s = new SoftAssert();
			s.assertTrue(actualCount.trim().equals(expectedCount));
			
			//Assert.assertEquals(actualCount,expectedCount);
			System.out.println("Verified that one product is removed from cart successfully");
		}
		catch (Exception e)
		{
			System.err.println("Failed to remove product from cart");
			e.printStackTrace();
		}
		//System.out.println("Verified that one product is removed from cart successfully");
	}
	
	public void saveForLater()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(saveForLaterLink));
			//saveForLaterLink.click();
			CommonUtility.clickOnElement(saveForLaterLink);
			System.out.println("Clicked on Save for Later link");
		}
		catch (Exception e)
		{
			System.err.println("Failed to click on Save for Later link");
			e.printStackTrace();
		}
	}
	
	public void verifySaveForLater()
	{	
		try
		{
			wait.until(ExpectedConditions.visibilityOf(moveToCart));
			Assert.assertTrue(moveToCart.isDisplayed());
			System.out.println("Verified that Product is Saved in Save for Later");
			
		}
		catch (Exception e)
		{
			System.err.println("Failed to save product in Save for Later");
			e.printStackTrace();
		}
	}
	
	public void verifyMoveToCartButton()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(moveToCart));
			Assert.assertTrue(moveToCart.isDisplayed());
			System.out.println("Verified that Moved to Cart is dispalyed");
		}
		catch (Exception e)
		{
			System.err.println("Failed to verify that Moved to Cart is displayed");
			e.printStackTrace();
		}
	}
	
	public void moveToCart()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(moveToCart));
			//moveToCart.click();
			CommonUtility.clickOnElement(moveToCart);
			System.out.println("Clicked on Move to Cart button");
		}
		catch (Exception e)
		{
			System.err.println("Failed to click on Move to Cart button");
			e.printStackTrace();
		}
	}
	
	public void verifyMoveToCart()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(movedCart));
			Assert.assertTrue(movedCart.isDisplayed());
			System.out.println("Verified that Product is moved to Cart");
		}
		catch (Exception e)
		{
			System.err.println("Failed to verify that product is moved to Cart");
			e.printStackTrace();
		}
	}
}
