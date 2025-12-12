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

import com.kms.katalon.core.testobject.ResponseObject

import com.kms.katalon.core.webservice.verification.WSResponseManager
import com.kms.katalon.core.testdata.reader.ExcelFactory as ExcelFactory



def appID, custID, clientAccountNumber, lookup1, lookup2, lookup3, phnNumber, email, amount

	nameSheet = "textToPay"
	dataFile = ExcelFactory.getExcelDataWithDefaultSheet("KatalonData/textToPay.xlsx", nameSheet, true)	
	numOfRows = dataFile.getRowNumbers()
	
	println(numOfRows)


	for (def row = 1; row <= numOfRows; row++)
	{

		appID = dataFile.getValue('appID', row)
		custID = dataFile.getValue('custID', row)
		clientAccountNumber = dataFile.getValue('clientAccountNumber', row)
		lookup1 = dataFile.getValue('lookup1', row)
		lookup2 = dataFile.getValue('lookup2', row)
		phnNumber = dataFile.getValue('phnNumber', row)
		email = dataFile.getValue('email', row)
		amount = dataFile.getValue('amount', row)
		
		println(appID)
		
		WS.sendRequest(findTestObject('REST SERVICE/TextToPay', [('appID') : appID, ('custID') : custID, ('clientAccountNumber'): clientAccountNumber, ('lookup1') : lookup1, ('lookup2') : lookup2
		            , ('phnNumber') : phnNumber, ('email') : email, ('amount') : amount]))
		
		ResponseObject response = WS.sendRequestAndVerify(findTestObject('REST SERVICE/TextToPay', [('appID') : appID, ('custID') : custID, ('clientAccountNumber'): clientAccountNumber, ('lookup1') : lookup1, ('lookup2') : lookup2
		            , ('phnNumber') : phnNumber, ('email') : email, ('amount') : amount]))
			
		println(response.responseText)
}