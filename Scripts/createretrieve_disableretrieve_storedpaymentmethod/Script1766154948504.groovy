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

import groovy.json.JsonSlurper
import groovy.json.JsonOutput

def clientAccNumber, appID, custID, paymentMethodType, routingNumber, accNumber, firstName, lastName, companyName, addressLine1, city, state, zip, country, createResponse

nameSheet = "createPaymentMethod"
dataFile = ExcelFactory.getExcelDataWithDefaultSheet("KatalonData/storedPaymentMethod.xlsx", nameSheet, true)
numOfRows = dataFile.getRowNumbers()


for (def row = 1; row <= numOfRows; row++)
	{

		clientAccNumber = Math.abs( new Random().nextInt(90000000)  ) + 10000000
		appID = dataFile.getValue('appID', row)
		custID = dataFile.getValue('custID', row)
		paymentMethodType = dataFile.getValue('paymentMethodType', row)
		routingNumber = dataFile.getValue('routingNumber', row)
		accNumber = Math.abs( new Random().nextInt(90000000)  ) + 10000000
		firstName = dataFile.getValue('firstName', row)
		lastName = dataFile.getValue('lastName', row)
		companyName = dataFile.getValue('companyName', row)
		addressLine1 = dataFile.getValue('addressLine1', row)
		city = dataFile.getValue('city', row)
		state = dataFile.getValue('state', row)
		zip = dataFile.getValue('zip', row)
		country = dataFile.getValue('country', row)
		
		ResponseObject response = WS.sendRequestAndVerify(findTestObject('REST SERVICE/createStoredPaymentMethod', [('clientAccountNumber') : clientAccNumber, ('applicationID') : appID, ('customerID'): custID, ('paymentMethodType') : paymentMethodType, ('accountNumber') : accNumber
					, ('routingNumber') : routingNumber, ('firstName') : firstName, ('lastName') : lastName,  ('companyName') : companyName, ('addressLine1') : addressLine1, ('city') : city, ('state') : state, ('zip') : zip, ('country') : country ]))
			
		println(response.responseText)
		
		createResponse = response.responseText
		
		// Converting String to Object
		def createResponseObj = new JsonSlurper().parseText(createResponse)		
		
		ResponseObject response1 = WS.sendRequestAndVerify(findTestObject('REST SERVICE/retrieveStoredPaymentMethod', [('clientAccountNumber') : clientAccNumber, ('customerID'): custID]))
		
		println(response1.responseText)
		
		ResponseObject response2 = WS.sendRequestAndVerify(findTestObject('REST SERVICE/disableStoredPaymentMethod', [('clientAccountNumber') : clientAccNumber, ('applicationID'): appID, ('customerID'): custID, ('paymentMethodID'): createResponseObj['paymentMethodID']]))
		
		println(response2.responseText)
		
		ResponseObject response3 = WS.sendRequestAndVerify(findTestObject('REST SERVICE/retrieveStoredPaymentMethod', [('clientAccountNumber') : clientAccNumber, ('customerID'): custID]))
		
		println(response3.responseText)
				
}

