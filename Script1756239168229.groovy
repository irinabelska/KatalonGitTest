import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.amway.com/')

WebUI.click(findTestObject('Object Repository/Sign in/Page_Amway United States  Start Your Own Bu_4ae6ec/span_See All Topics_amw-text amw-text--capitalize'))

WebUI.click(findTestObject('Object Repository/Sign in/Page_Amway United States  Start Your Own Bu_4ae6ec/span'))

WebUI.setText(findTestObject('Object Repository/Sign in/Page_Amway Login/input_Amway ID_username'), username)

WebUI.setEncryptedText(findTestObject('Object Repository/Sign in/Page_Amway Login/input_Password_password'), password)

WebUI.click(findTestObject('Object Repository/Sign in/Page_Amway Login/button_Password_btn btn-block baseButton bt_2be769'))

WebUI.closeBrowser()

