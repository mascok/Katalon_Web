
/**
 * This class is generated automatically by Katalon Studio and should not be modified or deleted.
 */

import enumeration.Operation

import java.lang.String

import com.kms.katalon.core.testobject.TestObject

import com.kms.katalon.core.model.FailureHandling



def static "general.main.sumNumber"(
    	int A	
     , 	int B	) {
    (new general.main()).sumNumber(
        	A
         , 	B)
}


def static "general.main.steps"() {
    (new general.main()).steps()
}


def static "training.calculate.calculation"(
    	int A	
     , 	int B	
     , 	Operation operation	) {
    (new training.calculate()).calculation(
        	A
         , 	B
         , 	operation)
}


def static "training.randomize.randomString"(
    	int length	) {
    (new training.randomize()).randomString(
        	length)
}


def static "training.randomize.random5DigitInt"() {
    (new training.randomize()).random5DigitInt()
}


def static "training.combine.openUrl"(
    	String url	) {
    (new training.combine()).openUrl(
        	url)
}


def static "com.katalon.plugin.keyword.calendar.SetDateCalendarKeyword.setDate"(
    	TestObject to	
     , 	int day	
     , 	int month	
     , 	int year	
     , 	int slideTimeOut	
     , 	FailureHandling flowControl	) {
    (new com.katalon.plugin.keyword.calendar.SetDateCalendarKeyword()).setDate(
        	to
         , 	day
         , 	month
         , 	year
         , 	slideTimeOut
         , 	flowControl)
}
