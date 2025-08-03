Feature: "Verify Amazon Application"

Scenario: To verify the Home Page is loaded
When 			User enter the URL
Then 			Verify that Home Page should be loaded

Scenario: To verify Search for a Product
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
Then 			Verify that search results should be displayed

Scenario: To verify Clear the Search field
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User clears the Search input
And 			User Enter input as "earrings for girls stylish" in search field
Then 			Verify that search results should be displayed

Scenario: To verify Search Dropdown
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User clears the Search input
And  			User select option from search dropdown as Computers & Accessories
And 			User Enter input as "smart watch for women latest" in search field
Then 			Verify that "Computers & Accessories" should be selected in the Dropdown

Scenario: To verify navigate through All Menu Options
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User clicks on All Menu and select Mobiles, Computers
Then 			Verify that it should navigate to options

Scenario: To verify Home Page Slider
Given 		User on Home Page
When 		  User clicks the right side Slider 3 times, slider should respond to clicks

Scenario: To verify click on Help link in Footer
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User scrolls to footer and clicks on Help
Then 			Verify that User should be navigated to Help Page

Scenario: To verify Cart Icon
Given 		User on Home Page
When 			User clicks on Cart icon
Then 			Verify that Cart Page should be displayed

Scenario: To verify that Application is supported any language
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User mouse hover on Languages Hidden Popup, User select मराठी option
Then 			Verify that Page should be converted into "मराठी" Language

Scenario: Verify sort dropdown is clickable and options are visible
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
Then 			Verify that search results should be displayed
When 			User clicks on the sort product dropdown
Then 			All sort options should be visible

Scenario: Sort products by Price: Low to High
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
Then 			Verify that search results should be displayed
When 			User clicks on the sort product dropdown
And 			User selects sort by Price Low to High
Then 			Selected option should display Price Low to High

Scenario: Sort products by Price: High to Low
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
Then 			Verify that search results should be displayed
When 			User clicks on the sort product dropdown
And 			User selects sort by Price High to Low
Then 			Selected option should display Price High to Low

Scenario: Sort products by Best Sellers
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
Then 			Verify that search results should be displayed
When 			User clicks on the sort product dropdown
And 			User selects sort by Best Sellers
Then 			Selected option should display Best Sellers

Scenario: Filter products by color
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
Then 			Verify that search results should be displayed
When 			User selects a product color, result should converted into selected color

Scenario: Filter products by price range
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
Then 			Verify that search results should be displayed
When 			User sets the range from 50 to 150, result should converted into selected range

Scenario: To verify that User should click on targeted Product from Search results
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
And 			User clicks on targeted product from search result
Then 			Verify that targeted product should be clicked and all details should show 

Scenario: To verify add Product to Cart
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
And 			User clicks on targeted product from search result
Then 			Verify that targeted product should be clicked and all details should show 
Then 			Verify that Add to Cart button should be enabled
When 			User Clicks on Add To Cart
Then 			Verify that Product should be added to the Cart

Scenario: To verify Add product to wishlist without login
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
And 			User clicks on targeted product from search result
Then 			Verify that targeted product should be clicked and all details should show 
When 			User Clicks on Add to Wish List
Then 			Verify that User should be redirected to Sign in page

Scenario: To verify Cart Page is loaded
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
And 			User clicks on targeted product from search result
Then 			Verify that targeted product should be clicked and all details should show 
Then 			Verify that Add to Cart button should be enabled
When 			User Clicks on Add To Cart
Then 			Verify that Product should be added to the Cart
When 			User clicks on Cart icon
Then 			Verify that Cart Page should display

Scenario: To verify Increase product quantity in cart
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
And 			User clicks on targeted product from search result
Then 			Verify that targeted product should be clicked and all details should show
And 			Verify that Add to Cart button should be enabled
When 			User Clicks on Add To Cart
Then 			Verify that Product should be added to the Cart
When 			User clicks on Cart icon
Then 			Verify that Cart Page should display
Given 		User on Cart Page
Then 			Verify that Plus button should be enabled
When 			User clicks the plus button twice
Then 			Verify that Product should be added to Cart and count is "3"

Scenario: To verify Decrease product quantity in cart
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
And 			User clicks on targeted product from search result
Then 			Verify that targeted product should be clicked and all details should show 
And 			Verify that Add to Cart button should be enabled
When 			User Clicks on Add To Cart
Then 			Verify that Product should be added to the Cart
When 			User clicks on Cart icon
Then 			Verify that Cart Page should display
Given 		User on Cart Page
Then 			Verify that Plus button should be enabled
When 			User clicks the plus button twice
Then 			Verify that Product should be added to Cart and count is "3"
Then 			Verify that Minus button should be displayed
When 			User clicks the minus button
Then  		Verify that Product should be removed from Cart and total cart count is "2"

Scenario: To verify Save a product for Later
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
And 			User clicks on targeted product from search result
Then 			Verify that targeted product should be clicked and all details should show
And 			Verify that Add to Cart button should be enabled
When 			User Clicks on Add To Cart
Then 			Verify that Product should be added to the Cart
When 			User clicks on Cart icon
Then 			Verify that Cart Page should display
Given 		User on Cart Page
When 			User clicks on Save for Later
Then 			Verify that the item should move to Save for Later

Scenario: Verify Move product back to Cart
When 			User enter the URL
Then 			Verify that Home Page should be loaded
Given 		User on Home Page
When 			User Enter input as "earrings" in search field
And 			User clicks on targeted product from search result
Then 			Verify that targeted product should be clicked and all details should show 
And 			Verify that Add to Cart button should be enabled
When 			User Clicks on Add To Cart
Then 			Verify that Product should be added to the Cart
When 			User clicks on Cart icon
Then 			Verify that Cart Page should display
Given 		User on Cart Page
When 			User clicks on Save for Later
Then 			Verify that the item should move to Save for Later
Then 			Verify that Move to Cart button should be displayed
When 			User clicks on Move to Cart
Then 			Verify that Product should move to Cart

