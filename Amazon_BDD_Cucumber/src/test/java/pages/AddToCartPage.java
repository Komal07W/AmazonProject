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

import utility.CommonUtility;


public class AddToCartPage 
{	
	@FindBy (xpath = "(//div[@class='s-image-padding'])[3]")
	private WebElement clickOnProduct;
	
	@FindBy (id = "productTitle")
	private WebElement clickedProduct;
	
	@FindBy (xpath = "//input[@title='Add to Shopping Cart']")
	private WebElement addToCart;
	
	@FindBy (xpath = "//h1[@class='a-size-medium-plus a-color-base sw-atc-text a-text-bold']")
	private WebElement addedToCartMsg;
	
	@FindBy (xpath = "//a[text()=' Add to Wish List ']")
	private WebElement addWishList;

	@FindBy (xpath = "//h3[text()=' Product details ']")
	private WebElement text;
	
	@FindBy (xpath = "//i[@class='a-icon a-icon-logo']")
	private WebElement signLogo;
	
	private Wait<WebDriver> wait;
	
	public AddToCartPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofMillis(5000));
	}
	
	public void clickOnProduct()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(clickOnProduct));
			//clickOnProduct.click();
			CommonUtility.clickOnElement(clickOnProduct);
			String productText = clickedProduct.getText();
			System.out.println("Product name is : "+productText);
			System.out.println("Clicked on targeted Product");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to click on targeted Product");
			e.printStackTrace();
		}
	}
	
	public void verifyClickOnProduct()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(text));
			Assert.assertTrue(text.isDisplayed());
			System.out.println("Verified that cliked on targeted product");
		}
		catch (Exception e)
		{
			System.err.println("Failed to verify click on targeted product");
			e.printStackTrace();
		}
	}
	
	public void verifyAddToCartButton()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(addToCart));
			boolean cartResult = addToCart.isEnabled();
			Assert.assertTrue(cartResult);
			System.out.println("Add to Cart button is enabled");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed, Add to Cart button is not enable");
			e.printStackTrace();
		}
	}
	
	public void addToCart()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(addToCart));
			//addToCart.click();
			CommonUtility.clickOnElement(addToCart);
			System.out.println("Clicked on Add to Cart button");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to click on Add To Cart button");
			e.printStackTrace();
		}
	}
	
	public void verifyAddedProduct()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(addedToCartMsg));
			Assert.assertTrue(addedToCartMsg.isDisplayed());
			System.out.println("Product is added successfully into Cart");
		}
		catch (Exception e)
		{
			System.err.println("Failed to add product into Cart");
			e.printStackTrace();
		}
	}
	
	public void addWishList()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(addWishList));
			//addWishList.click();
			CommonUtility.clickOnElement(addWishList);
			System.out.println("Clicked on Add to wishlist button");	
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to click on Add to Wishlist");
			e.printStackTrace();
		}
	}

	public void verifyAddToWishList()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(signLogo));
			boolean result = signLogo.isDisplayed();
			Assert.assertTrue(result);
			System.out.println("Verfied that Sign in Page is displayed");
		}
		catch (Exception e)
		{
			System.err.println("Failed to Add product to wish list");
			e.printStackTrace();
		}
	}
}
