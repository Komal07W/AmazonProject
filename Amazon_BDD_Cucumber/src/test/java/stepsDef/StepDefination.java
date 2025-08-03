package stepsDef;

import core.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AddRemoveSaveForLaterPage;
import pages.AddToCartPage;
import pages.HomePage;
import pages.ProductSortFilterPage;

public class StepDefination extends DriverFactory
{
	private HomePage homePage;
	private AddToCartPage addToCartPage;
	private AddRemoveSaveForLaterPage addRemoveSaveForLaterPage;
	private ProductSortFilterPage productSortFilterPage;
	
	@When("User enter the URL")
	public void launch_Application() 
	{
		System.out.println("Launch Application");
	}
	
	@Then("Verify that Home Page should be loaded")
	public void verify_Home_Page() throws InterruptedException 
	{
	    homePage = new HomePage(driver);
	    homePage.verifyHomePage();
	    Thread.sleep(3000);
	}
	
	@Given("User on Home Page")
	public void home_Page() throws InterruptedException
	{
		System.out.println("Home Page");
		 Thread.sleep(3000);
	}
	
	@When("User Enter input as {string} in search field")
	public void search_Product(String product) throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.searchProduct(product);
		Thread.sleep(3000);
	}
	
	@Then("Verify that search results should be displayed")
	public void verify_Search_Result() throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.verifySearchResult();
		Thread.sleep(3000);
	}

	@When("User clears the Search input")
	public void clear_Data() throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.clearData();
		Thread.sleep(3000);
	}

	@And("User select option from search dropdown as Computers & Accessories")
	public void search_DropDown() throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.searchDropDown();
		Thread.sleep(3000);
	}
	
	@Then("Verify that {string} should be selected in the Dropdown")
	public void verifySearchDropDown(String expected_Option) throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.verifySearchDropDown(expected_Option);
		Thread.sleep(3000);
	}
	
	@When("User clicks on All Menu and select Mobiles, Computers")
	public void all_Menus() throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.allMenus();
		Thread.sleep(3000);
	}
	
	@Then("Verify that it should navigate to options")
	public void verify_AllMenus() throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.verifyAllMenus();
		Thread.sleep(3000);
	}
	
	@When("User clicks the right side Slider 3 times, slider should respond to clicks")
	public void home_Page_Slider() throws InterruptedException
	{
		homePage = new HomePage(driver);
		driver.navigate().refresh();
		homePage.homePageSlider();
		Thread.sleep(3000);
	}
	
	@When("User scrolls to footer and clicks on Help")
	public void footer_Help_Link() throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.footerHelpLink();
		Thread.sleep(3000);
	}
	
	@Then("Verify that User should be navigated to Help Page")
	public void verify_Help_Page() throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.verifyHelpPage();
		driver.navigate().back();
		Thread.sleep(3000);
	}
	
	@When("User clicks on Cart icon")
	public void cart_Icon() throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.cartIcon();
		Thread.sleep(3000);
	}
	
	@Then("Verify that Cart Page should be displayed")
	public void verify_Cart_Icon() throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.verifyCartIcon();
		Thread.sleep(3000);
		//driver.navigate().back();
	}
	
	@When("User mouse hover on Languages Hidden Popup, User select मराठी option")
	//@And ("User select 'मराठी' option")
	public void languages_Hidden_PopUp() throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.languagesHiddenPopUp();
		Thread.sleep(3000);
	}
	
	@Then("Verify that Page should be converted into {string} Language")
	public void verify_Language(String expected_Text) throws InterruptedException
	{
		homePage = new HomePage(driver);
		homePage.verifyLanguage(expected_Text);
		Thread.sleep(3000);
	}
	
	@When("User clicks on the sort product dropdown")
	public void sort_Product() throws InterruptedException
	{
		productSortFilterPage = new ProductSortFilterPage(driver);
		Thread.sleep(2000);
		productSortFilterPage.sortProduct();
		Thread.sleep(3000);	
	}
	
	@Then("All sort options should be visible")
	public void verify_Sort_Product_DropDown() throws InterruptedException
	{
		productSortFilterPage = new ProductSortFilterPage(driver);
		Thread.sleep(2000);
		productSortFilterPage.verifySortProductDropDown();
		Thread.sleep(3000);
	}
	
	@And("User selects sort by Price Low to High")
	public void sort_Product_ByOption1() throws InterruptedException
	{
		productSortFilterPage = new ProductSortFilterPage(driver);
		Thread.sleep(2000);
		productSortFilterPage.sortProductByOption1();
		Thread.sleep(3000);
	}
	
	@Then("Selected option should display Price Low to High")
	public void verify_Sort_Product_ByOption1() throws InterruptedException
	{
		productSortFilterPage = new ProductSortFilterPage(driver);
		Thread.sleep(2000);
		productSortFilterPage.verifySortProductByOption1();
		Thread.sleep(3000);
	}
	
	@And("User selects sort by Price High to Low")
	public void sort_Product_ByOption2() throws InterruptedException
	{
		productSortFilterPage = new ProductSortFilterPage(driver);
		Thread.sleep(2000);
		productSortFilterPage.sortProductByOption2();
		Thread.sleep(3000);
	}
	
	@Then("Selected option should display Price High to Low")
	public void verify_Sort_Product_ByOption2() throws InterruptedException
	{
		productSortFilterPage = new ProductSortFilterPage(driver);
		Thread.sleep(2000);
		productSortFilterPage.verifySortProductByOption2();
		Thread.sleep(3000);
	}
	
	@And("User selects sort by Best Sellers")
	public void sort_Product_ByOption3() throws InterruptedException
	{
		productSortFilterPage = new ProductSortFilterPage(driver);
		Thread.sleep(2000);
		productSortFilterPage.sortProductByOption3();
		Thread.sleep(3000);
	}
	
	@Then("Selected option should display Best Sellers")
	public void verify_Sort_Product_ByOption3() throws InterruptedException
	{
		productSortFilterPage = new ProductSortFilterPage(driver);
		Thread.sleep(2000);
		productSortFilterPage.verifySortProductByOption3();
		Thread.sleep(3000);
	}
	
	@When("User selects a product color, result should converted into selected color")
	public void colour_Of_Product() throws InterruptedException
	{
		productSortFilterPage = new ProductSortFilterPage(driver);
		Thread.sleep(2000);
		productSortFilterPage.colourOfProduct();
		Thread.sleep(3000);
	}
	
	@When("User sets the range from 50 to 150, result should converted into selected range")
	public void price_Of_Product() throws InterruptedException
	{
		productSortFilterPage = new ProductSortFilterPage(driver);
		Thread.sleep(2000);
		productSortFilterPage.priceOfProduct();
		Thread.sleep(3000);
	}
	
	@And("User clicks on targeted product from search result")
	public void click_On_Product() throws InterruptedException
	{
		Thread.sleep(2000);
		addToCartPage = new AddToCartPage(driver);
		addToCartPage.clickOnProduct();
		Thread.sleep(3000);
	}
	
	@Then("Verify that targeted product should be clicked and all details should show")
	public void verify_Click_OnProduct() throws InterruptedException
	{
		addToCartPage = new AddToCartPage(driver);
		addToCartPage.verifyClickOnProduct();
		Thread.sleep(3000);
	}

	@Then("Verify that Add to Cart button should be enabled")
	public void verify_Add_To_Cart_Button() throws InterruptedException
	{
		addToCartPage = new AddToCartPage(driver);
		addToCartPage.verifyAddToCartButton();
		Thread.sleep(3000);
	}
	
	@When("User Clicks on Add To Cart")
	public void addToCart() throws InterruptedException
	{
		addToCartPage = new AddToCartPage(driver);
		addToCartPage.addToCart();
		Thread.sleep(3000);
	}
	
	@Then("Verify that Product should be added to the Cart")
	public void verify_Added_Product() throws InterruptedException
	{
		addToCartPage = new AddToCartPage(driver);
		addToCartPage.verifyAddedProduct();
		Thread.sleep(3000);
	}
	
	@When("User Clicks on Add to Wish List")
	public void add_WishList() throws InterruptedException
	{
		addToCartPage = new AddToCartPage(driver);
		addToCartPage.addWishList();
		Thread.sleep(3000);
	}
	
	@Then("Verify that User should be redirected to Sign in page")
	public void verify_Add_To_WishList() throws InterruptedException
	{
		addToCartPage = new AddToCartPage(driver);
		addToCartPage.verifyAddToWishList();
		Thread.sleep(3000);
	}
	
	@Then("Verify that Cart Page should display")
	public void verify_Cart_Page() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.verifyCartPage();
		Thread.sleep(3000);
	}
	
	@Given("User on Cart Page")
	public void cart_Page() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		Thread.sleep(3000);
	}
	
	@Then("Verify that Plus button should be enabled")
	public void verify_Plus_Button() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.verifyPlusButton();
		Thread.sleep(3000);
	}
	
	@When("User clicks the plus button twice")
	public void add_Product() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.addProduct();
		driver.navigate().refresh();
		Thread.sleep(3000);
	}
	
	@Then("Verify that Product should be added to Cart and count is {string}")
	public void verifyAddedProduct(String expected_Count) throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.verifyAddedProduct(expected_Count);
		Thread.sleep(3000);
	}
	
	@Then("Verify that Minus button should be displayed")
	public void verify_Minus_Button() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.verifyMinusButton();
		Thread.sleep(3000);
	}
	
	@When("User clicks the minus button")
	public void remove_Product() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.removeProduct();
		driver.navigate().refresh();
		Thread.sleep(3000);
	}
	
	@Then("Verify that Product should be removed from Cart and total cart count is {string}")
	public void verifyRemovedProduct(String expected_Count) throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.verifyRemovedProduct(expected_Count);
		Thread.sleep(3000);
	}
	
	@When("User clicks on Save for Later")
	public void save_For_Later() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.saveForLater();
		Thread.sleep(3000);
	}
	
	@Then("Verify that the item should move to Save for Later")
	public void verify_Save_ForLater() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.verifySaveForLater();
		Thread.sleep(3000);
	}
	
	@Then("Verify that Move to Cart button should be displayed")
	public void verify_Move_ToCartButton() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.verifyMoveToCartButton();
		Thread.sleep(3000);
	}
	
	@When("User clicks on Move to Cart")
	public void move_To_Cart() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.moveToCart();
		Thread.sleep(3000);
	}
	
	@Then("Verify that Product should move to Cart")
	public void verify_Move_To_Cart() throws InterruptedException
	{
		addRemoveSaveForLaterPage = new AddRemoveSaveForLaterPage(driver);
		addRemoveSaveForLaterPage.verifyMoveToCart();
		Thread.sleep(3000);
	}	
}
