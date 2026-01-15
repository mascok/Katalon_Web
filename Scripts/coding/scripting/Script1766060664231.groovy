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

String namaLengkap = "123"

String nama_lengkap = "Yudha Putra Nusa"

//println(nama_lengkap)

if (namaLengkap != '') {
	String kendaraan = "andong"
	
//	println(kendaraan)
}

//println(GlobalVariable.makanan)

String hewan = "Jerapah"

String tumbuhan = "Wortel"

//println(hewan + " makan " + tumbuhan)

//println("${hewan} makan ${tumbuhan}")

// Jerapah makan Wortel

//ArrayList brand = ["Honda", "Toyota", "Daihatsu", "Suzuki", "Wuling", "Chery"]

//println(brand[4])

//println(brand.size())

//brand.add("Yamaha")

//println(brand)

//brand.pop()

//println(brand)

int umur = 26

/*
 * Jika umur < 17 maka muda
 * Jika umur 17 - 25 maka remaja
 * Jika umur > 25 maka tua
 */

//if (umur < 17) {
//	println("muda")
//	
//} else if (umur >= 17 && umur <= 25) {
//	println("remaja")
//	
//} else {
//	println("tua")
//	
//}
//
//if (umur < 17) {
//	println("muda")
//	
//} else if (umur > 25) {
//	println("tua")
//	
//} else {
//	println("remaja")
//}


ArrayList brand = ["Honda", "Toyota", "Daihatsu", "Suzuki", "Wuling", "Chery"]

brand.remove(brand.size()-1)

for (i = 0 ; i < brand.size() ; i++) {
	println("nilai i=" + i + " || " + brand[i])
}

// while dibawah ini hasilnya sama dengan for diatas (-_-)
int x = 0

while (x < brand.size()) {
	println("nilai x=" + x + " || " + brand[x])
	x++
}

// anggap button_login adalah element dari loading animation (^o^)/```
def loadingExist = WebUI.verifyElementVisible(findTestObject('Object Repository/saucedemo/login/button_login'))

while (loadingExist) {
	WebUI.delay(2)
	
	loadingExist = WebUI.verifyElementVisible(findTestObject('Object Repository/saucedemo/login/button_login'))
}

WebUI.click(findTestObject('null'))

def nama = true













