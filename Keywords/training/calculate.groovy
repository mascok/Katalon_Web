package training

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static org.assertj.core.api.Assertions.assertThatReflectiveOperationException

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import enumeration.Operation
import internal.GlobalVariable

public class calculate {

	private static int sumAmount(int A, int B) {
		int C = A + B
		return C
	}

	private static int minAmount(int A, int B) {
		int C = A - B
		return C
	}

	private static int divideAmount(int A, int B) {
		int C = A / B
		return C
	}

	private static int multiplyAmount(int A, int B) {
		int C = A * B
		return C
	}

	@Keyword
	public static int calculation(int A, int B, Operation operation) {
		switch(operation) {
			case Operation.PLUS:
				return sumAmount(A, B);

			case Operation.MINUS:
				return minAmount(A, B);

			case Operation.DIVIDE:
				return divideAmount(A, B);

			case Operation.MULTIPLY:
				return multiplyAmount(A, B);
		}
	}
}
