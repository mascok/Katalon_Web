import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import training.combine as CM

//WebUI.openBrowser('saucedemo.com')

CM.openUrl("saucedemo.com")

WebUI.setText(findTestObject('saucedemo/login/field_username_password', ['field' : 'username']), user)

WebUI.setText(findTestObject('saucedemo/login/field_username_password', ['field' : 'password']), pass)

WebUI.click(findTestObject('saucedemo/login/button_login'))

if (error_message != '') {
	String getErrorText = WebUI.getText(findTestObject('Object Repository/saucedemo/login/label_error_message')) 
	
	WebUI.verifyMatch(getErrorText, error_message, false)
} else {
	
	WebUI.verifyElementVisible(findTestObject('Object Repository/saucedemo/product/label_page', ['name' : 'Products', 'test' : 'title']))
}

