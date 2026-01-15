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

// Product yang akan di beli
ArrayList items = ['Backpack', 'Bike Light', 'Bolt T-Shirt']

// Melakukan pengulangan agar mengurangi redundancy code
int itemCount = items.size()

for (i = 0 ; i < itemCount ; i++) {
	WebUI.click(findTestObject('Object Repository/saucedemo/product/button_add_to_cart', ['item' : 'Sauce Labs ' + items[i]]))
}

// Mengambil text pada cart badge
String cartBadge = WebUI.getText(findTestObject('Object Repository/saucedemo/product/label_cart'))

// Menghitung jumlah barang yang kita pilih
String countToString = itemCount.toString()

// verify jumlah cart badge sesuai dengan item yang dipilih
WebUI.verifyMatch(cartBadge, countToString, false)

// Klik lanjut ke halaman cart
WebUI.click(findTestObject('Object Repository/saucedemo/product/button_cart'))

// Verify halaman cart muncul
WebUI.verifyElementVisible(findTestObject('Object Repository/saucedemo/product/label_page', ['name' : 'Your Cart', 'test' : 'title']))
