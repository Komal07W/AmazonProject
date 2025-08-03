package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import utility.CommonUtility;

public class HomePage 
{
	@FindBy (css = "#nav-logo-sprites")
	private WebElement logo;
	
	@FindBy (xpath = "//button[text()='Continue shopping']")
	private WebElement continueShoppingWindow;
	
	@FindBy (xpath = "//input[@id='twotabsearchtextbox']")
	private WebElement search;
	
	@FindBy (xpath = "//span[@data-component-type='s-search-results']")
	private List<WebElement> allProduct;

	@FindBy (id = "searchDropdownBox")
	private WebElement searchDropDown;
	
	@FindBy (xpath = "(//div[@class='nav-left'])[3]")
	private WebElement menuIcon;
	
	@FindBy (xpath = "//div[text()='Mobiles, Computers']")
	private WebElement mobileComputers;
	
	@FindBy (xpath = "//div[@id='hmenu-close-icon']")
	private WebElement cancelButton;
	
	@FindBy (xpath = "//div[text()='EN']")
	private WebElement languages;
	
	@FindBy (xpath = "(//span[text()='मराठी'])[1]")
	private WebElement marathi;
	
	@FindBy (xpath = "//div[@class='a-carousel-col a-carousel-right celwidget']")
	private WebElement slide;
	
	@FindBy (xpath = "(//span[@class='as-title-block-right'])[3]")
	private WebElement seeMore;
	
	@FindBy (xpath = "//a[text()='Help']")
	private WebElement help;
	
	@FindBy (xpath = "//div[@id='nav-cart-count-container']")
	private WebElement cartIcon;
	
	@FindBy (xpath = "(//a[@class='a-link-normal'])[3]")
	private WebElement slideImage;
	
	@FindBy (xpath = "//span[text()='Coupon']")
	private WebElement seeMoreEle;

	@FindBy (id = "helpsearch")
	private WebElement helpSearch;

	@FindBy (xpath = "(//span[text()='Sign in'])[2]")
	private WebElement cartSign;
			
	private Wait<WebDriver> wait;
	private JavascriptExecutor js;
	private Actions a ;
	private Select s;
	
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofMillis(6000));
		js = (JavascriptExecutor) driver;
		a = new Actions(driver);
	}
	
	public void verifyHomePage()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(logo));
			boolean result = logo.isDisplayed();
			Assert.assertTrue(result);
			System.out.println("Verified that Home Page is loaded");
			
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to load Home Page");
			e.printStackTrace();
		}
	}
	
	public void searchProduct(String product)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(search));
			search.sendKeys(product);
			search.submit();
			System.out.println("Product is searched");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to Search Product");
			e.printStackTrace();
		}
	}
		
	
	
	public void verifySearchResult()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(allProduct));
			Assert.assertTrue(!allProduct.isEmpty());
			System.out.println("Verified All Search results are found");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to verify search results");
			e.printStackTrace();
		}	
		
	}
	
	public void clearData()
	{
		try
		{
			search.clear();
			System.out.println("Clear Searched Data");
		}
		catch (Exception e)
		{
			System.err.println("Failed to clear searched data");
			e.printStackTrace();
		}
	}
	
	public void searchDropDown()
	{
		try
		{
			//wait.until(ExpectedConditions.visibilityOfAllElements(searchDropDown));
			s = new Select(searchDropDown);
			s.selectByVisibleText("Computers & Accessories");
			WebElement selectedOption = s.getFirstSelectedOption();
			System.out.println(selectedOption.getText());
			System.out.println("Options is selected from Search Dropdown : "+selectedOption.getText());
		}
		
		catch(Exception e)
		{
			System.out.println("Failed to select option from Search Dropdown");
			e.printStackTrace();
		}
	}
	
	public void verifySearchDropDown(String expectedOption)
	{
		try
		{
			s = new Select(searchDropDown);
			s.selectByVisibleText("Computers & Accessories");
			WebElement selectedOption = s.getFirstSelectedOption();
			System.out.println(selectedOption.getText());
			Assert.assertEquals(selectedOption.getText(), expectedOption);
			System.out.println("Verifed Search Dropdown : "+selectedOption.getText());
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to verify Search Dropdown");
			e.printStackTrace();
		}
	}
	
	public void allMenus() throws InterruptedException
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(menuIcon));
			Thread.sleep(2000);
			//menuIcon.click();
			CommonUtility.clickOnElement(menuIcon);
			try
			{
				wait.until(ExpectedConditions.visibilityOfAllElements(mobileComputers));
				Thread.sleep(2000);
				//mobileComputers.click();
				CommonUtility.clickOnElement(mobileComputers);
				System.out.println("Clicked on Mobile, Computers option");
			}
			catch(Exception e)
			{
				System.err.println("Failed to click on Mobile, Computers option");
				e.printStackTrace();
			}
			try
			{
				wait.until(ExpectedConditions.visibilityOfAllElements(cancelButton));
				Thread.sleep(3000);
				//cancelButton.click();
				CommonUtility.clickOnElement(cancelButton);
				System.out.println("Clicked on Cancel button");
				Thread.sleep(2000);
			}
			catch(Exception e)
			{
				System.err.println("Failed to click on cancel button");
				e.printStackTrace();
			}
			
			System.out.println("Clicked on all menu option");
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to click on menu option");
			e.printStackTrace();
		}
	}
	
	public void verifyAllMenus()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(menuIcon));
			boolean menuResult = menuIcon.isDisplayed();
			Assert.assertTrue(menuResult);
			System.out.println("Verified that all menu options are clicked");
			
		}
		
		catch (Exception e)
		{
			System.err.println("Failed to click on menu option");
			e.printStackTrace();
		}
	}
	
	public void homePageSlider() throws InterruptedException
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(slide));
			//slide.click();
			CommonUtility.clickOnElement(slide);
			Thread.sleep(2000);
			try
			{
				wait.until(ExpectedConditions.visibilityOfAllElements(slide));
				//slide.click();
				CommonUtility.clickOnElement(slide);
				System.out.println("Clicked on slider 1st time");
				Thread.sleep(2000);
			}
			catch(Exception e)
			{
				System.err.println("Failed to click on slider");
				e.printStackTrace();
			}
			
			try
			{
				wait.until(ExpectedConditions.visibilityOfAllElements(slide));
				//slide.click();
				CommonUtility.clickOnElement(slide);
				System.out.println("Clicked on slider 2nd time");
				Thread.sleep(2000);
			}
			catch(Exception e)
			{
				System.err.println("Failed to click on slider");
				e.printStackTrace();
			}
			try
			{
				wait.until(ExpectedConditions.visibilityOfAllElements(slide));
				//slide.click();
				CommonUtility.clickOnElement(slide);
				System.out.println("Clicked on slider 3rd time");
				Thread.sleep(2000);
			}
			catch(Exception e)
			{
				System.err.println("Failed to click on slider");
				e.printStackTrace();
			}
			
			System.out.println("Clicked on slider 3 times");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to clicked on slider");
			e.printStackTrace();
		}
	}
	
	public void footerHelpLink()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(help));
			js.executeScript("arguments[0].scrollIntoView(true)", help);
			//help.click();
			CommonUtility.clickOnElement(help);
			System.out.println("Clicked on Help link");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to click on Help link");
			e.printStackTrace();
		}
	}
	
	public void verifyHelpPage()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(helpSearch));
			boolean helpResult = helpSearch.isDisplayed();
			Assert.assertTrue(helpResult);
			System.out.println("Verifed that Page is navigated to Help Page");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to verify that Page is navigated to Help Page");
			e.printStackTrace();
		}
	}
	
	public void cartIcon()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(cartIcon));
			//cartIcon.click();
			CommonUtility.clickOnElement(cartIcon);
			System.out.println("Clicked on Cart Icon");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to click on Cart Icon");
			e.printStackTrace();
		}
		
	}
	
	public void verifyCartIcon()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(cartSign));
			Assert.assertTrue(cartSign.isDisplayed());
			System.out.println("Verified that after cliking on Cart icon, It is navigated to Cart Page");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to verify that Page is navigated to Cart Page");
			e.printStackTrace();
		}
	}
	
	public void languagesHiddenPopUp() throws InterruptedException
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(languages));
			a.moveToElement(languages).perform();
			try
			{
				wait.until(ExpectedConditions.visibilityOfAllElements(marathi));
				Thread.sleep(5000);
				//marathi.click();
				CommonUtility.clickOnElement(marathi);
				System.out.println("Selected marathi option");
			}
			
			catch (Exception e)
			{
				System.err.println("Failed to select marathi option from Hidden popup");
				e.printStackTrace();
			}
			
			System.out.println("Mouse hovered on language Hidden Popup");
		}
		catch(Exception e)
		{
			System.err.println("Failed to mouse hover on language Hidden Popup");
			e.printStackTrace();
		}
	}
	
	public void verifyLanguage(String expectedText)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(marathi));
			String actualText = marathi.getText();
			Assert.assertTrue(actualText.trim().equals(expectedText));
			System.out.println("Verified that Page is converted into Marathi Language");
		}
		
		catch(Exception e)
		{
			System.err.println("Failed to verify that Page is converted into Marathi Language");
			e.printStackTrace();
		}
	}
}
