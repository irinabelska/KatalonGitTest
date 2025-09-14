package amway_web
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.TestObject
import com.lowagie.text.List

class CartActions {

	@Keyword
	def clickOnShoppingCart() {
		// Define the shopping cart icon using XPath or CSS selector
		TestObject cartIcon = new TestObject('shoppingCartIcon')
		cartIcon.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, "//a[@aria-label='Shopping Cart']")

		// Wait for the cart icon to be visible
		WebUI.waitForElementVisible(cartIcon, 10)

		// Click on the cart icon
		WebUI.click(cartIcon)

		// Optional: Log success
		WebUI.comment("🛒 Shopping cart icon clicked successfully.")
	}
}


//how to use in test cases//

//import amway.CartActions
//CartActions cart = new CartActions()
//cart.clickOnShoppingCart()







class CartActions {
	/**
	 * Refresh browser
	 */
	@Keyword
	def refreshBrowser() {
		KeywordUtil.logInfo("Refreshing")
		WebDriver webDriver = DriverFactory.getWebDriver()
		webDriver.navigate().refresh()
		KeywordUtil.markPassed("Refresh successfully")
	}

	/**
	 * Click element
	 * @param to Katalon test object
	 */
	@Keyword
	def clickElement(TestObject to) {
		try {
			WebElement element = WebUiBuiltInKeywords.findWebElement(to);
			KeywordUtil.logInfo("Clicking element")
			element.click()
			KeywordUtil.markPassed("Element has been clicked")
		} catch (WebElementNotFoundException e) {
			KeywordUtil.markFailed("Element not found")
		} catch (Exception e) {
			KeywordUtil.markFailed("Fail to click on element")
		}
	}

	/**
	 * Get all rows of HTML table
	 * @param table Katalon test object represent for HTML table
	 * @param outerTagName outer tag name of TR tag, usually is TBODY
	 * @return All rows inside HTML table
	 */
	@Keyword
	def List<WebElement> getHtmlTableRows(TestObject table, String outerTagName) {
		WebElement mailList = WebUiBuiltInKeywords.findWebElement(table)
		List<WebElement> selectedRows = mailList.findElements(By.xpath("./" + outerTagName + "/tr"))
		return selectedRows
	}
}