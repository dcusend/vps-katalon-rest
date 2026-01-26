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



def appID, custID, clientAccountNumber, lookup1, lookup2, lookup3, phnNumber, email, amount

// Get today's date
def today = new Date()

println(today)
// Add 7 days to the current date
def futureDate = today + 7

println(futureDate)
// Format the future date
def formattedFutureDate = futureDate.format('MMddyyyy')

	nameSheet = "textToPay"
	dataFile = ExcelFactory.getExcelDataWithDefaultSheet("KatalonData/textToPay.xlsx", nameSheet, true)	
	pathSharedDataUDF = ExcelFactory.getExcelDataWithDefaultSheet("KatalonData/NormalizedSharedData.xlsx", "UDFDATA" , true)	
	pathSharedDataAddress = ExcelFactory.getExcelDataWithDefaultSheet("KatalonData/NormalizedSharedData.xlsx", "AddressData" , true)
	pathSharedDataEmail = ExcelFactory.getExcelDataWithDefaultSheet("KatalonData/NormalizedSharedData.xlsx", "EmailAndPhoneData" , true)
	
	
	ExcelFactory.getExcelDataWithDefaultSheet("KatalonData/textToPay.xlsx", nameSheet, true)
	numOfRows = dataFile.getRowNumbers()
	
	println(numOfRows)


	for (def row = 1; row <= numOfRows; row++)
	{

		appID = dataFile.getValue('appID', row)
		custID = dataFile.getValue('custID', row)
		amount = dataFile.getValue('amount', row)
		clientAccountNumber = dataFile.getValue('clientAccountNumber', row)
		isBillLookup = dataFile.getValue('isBillLookup', row)
		lookup1 = dataFile.getValue('lookup1', row)
		lookup2 = dataFile.getValue('lookup2', row)
		lookup3 = dataFile.getValue('lookup3', row)
		
		email = pathSharedDataEmail.getValue('Email', 1)
		phoneNumber = pathSharedDataEmail.getValue('Phone', 1)
		line1 = pathSharedDataAddress.getValue('AL1', 1)
		line2 = pathSharedDataAddress.getValue('AL2', 1)
		city = pathSharedDataAddress.getValue('City', 1)
		state = pathSharedDataAddress.getValue('State', 1)
		postalcode = pathSharedDataAddress.getValue('PostalCode', 1)
		udf1 = pathSharedDataUDF.getValue('UDF1', 1)
		udf2 = pathSharedDataUDF.getValue('UDF2', 1)
		udf3 = pathSharedDataUDF.getValue('UDF3', 1)
		udf4 = pathSharedDataUDF.getValue('UDF4', 1)
		udf5 = pathSharedDataUDF.getValue('UDF5', 1)
		udf6 = pathSharedDataUDF.getValue('UDF6', 1)
		udf7 = pathSharedDataUDF.getValue('UDF7', 1)
		udf8 = pathSharedDataUDF.getValue('UDF8', 1)
		udf9 = pathSharedDataUDF.getValue('UDF9', 1)
		udf10 = pathSharedDataUDF.getValue('UDF10', 1)
		
				
		ResponseObject response = WS.sendRequestAndVerify(findTestObject('REST SERVICE/TextToPay', [('applicationID') : appID, ('customerID') : custID,  ('phoneNumber') : phoneNumber,('amount') : amount, ('clientAccountNumber'): clientAccountNumber, ('lookup1') : lookup1, ('lookup2') : lookup2, 
		            ('lookup3') : lookup3 , ('email') : email,  ('line1') : line1, ('line2') : line2, ('city') : city, ('state') : state, ('postalCode') : postalcode, ('udf1') : udf1,
					('udf2') : udf2, ('udf3') : udf3, ('udf4') : udf4, ('udf5') : udf5, ('udf6') : udf6, ('udf7') : udf7, ('udf8') : udf8, ('udf9') : udf9, ('udf10') : udf10,]))
			
		println(response.responseText)
		
		createResponse = response.responseText
		
		// Converting String to Object
		def createResponseObj = new JsonSlurper().parseText(createResponse)
		
		assert createResponseObj['applicationID'] == appID

		assert createResponseObj["customerID"] == custID

		assert createResponseObj["amount"] == amount

		assert createResponseObj["clientAccountNumber"] == clientAccountNumber

		assert  createResponseObj["phoneNumber"] == phoneNumber

		assert  createResponseObj["isPaymentLinkGenerated"] == true

		assert createResponseObj["errorCode"] == "0"

		WebUI.openBrowser(createResponseObj["paymentLink"])
		
		// Select PersonalCheck Payment Method
		WebUI.click(findTestObject('Object Repository/IWP_Bootstrap/Page_SelectPaymentMethod_Bootstrap/input_Pay by Credit or Debit Card'))
		
		// Select Continue on Confirm page
		WebUI.click(findTestObject('Object Repository/IWP_Bootstrap/Page_SelectPaymentMethod_Bootstrap/input_payNowSubmit'))
		
		isRequiredTextPresent = true
		
//		WebUI.delay(10)
		if(isRequiredTextPresent) {
			if(WebUI.verifyElementAttributeValue(findTestObject('Object Repository/IWP_Bootstrap/Page_PaymentEntryCC_Bootstrap/input_billingName'), "value", "Lora Nash", 10)) {
				isRequiredTextPresent = true
				println(isRequiredTextPresent)
				
			}
			else {
				isRequiredTextPresent = false
			}
		}

		if(isRequiredTextPresent) {
			if(WebUI.verifyElementAttributeValue(findTestObject('Object Repository/IWP_Bootstrap/Page_PaymentEntryCC_Bootstrap/input_billingAddress'), "value", "100 slim street", 10)) {				
				isRequiredTextPresent = true
				println(isRequiredTextPresent)
				
			}
			else {
				isRequiredTextPresent = false
			}
		}
		if(isRequiredTextPresent) {
			if(WebUI.verifyElementAttributeValue(findTestObject('Object Repository/IWP_Bootstrap/Page_PaymentEntryCC_Bootstrap/input_billingZip'), "value", "22201", 10)) {				
				isRequiredTextPresent = true
				println(isRequiredTextPresent)
				
			}
			else {
				isRequiredTextPresent = false
			}
		}
		if(isRequiredTextPresent) {
			if(WebUI.verifyElementAttributeValue(findTestObject('Object Repository/IWP_Bootstrap/Page_PaymentEntryCC_Bootstrap/input_City'), "value", "Arlington", 10)) {
				isRequiredTextPresent = true
				println(isRequiredTextPresent)
				
			}
			else {
				isRequiredTextPresent = false
			}
		}
		if(isRequiredTextPresent) {
			if(WebUI.verifyElementAttributeValue(findTestObject('Object Repository/IWP_Bootstrap/Page_PaymentEntryCC_Bootstrap/input_Country'), "value", "United States", 10)) {
				isRequiredTextPresent = true
				println(isRequiredTextPresent)
				
			}
			else {
				isRequiredTextPresent = false
			}
		}
		if(isRequiredTextPresent) {
			if(WebUI.verifyElementAttributeValue(findTestObject('Object Repository/IWP_Bootstrap/Page_PaymentEntryCC_Bootstrap/input_State'), "value", "Virginia", 10)) {
				isRequiredTextPresent = true
				println(isRequiredTextPresent)
				
			}
			else {
				isRequiredTextPresent = false
			}
		}
		if(isRequiredTextPresent) {
			if(WebUI.verifyElementAttributeValue(findTestObject('Object Repository/IWP_Bootstrap/Page_PaymentEntryCC_Bootstrap/input_amount'), "value", "20.00", 10)) {				
				isRequiredTextPresent = true
				println(isRequiredTextPresent)
				
			}
			else {
				isRequiredTextPresent = false
			}
		}
		if(isRequiredTextPresent) {
			if(WebUI.verifyElementAttributeValue(findTestObject('Object Repository/IWP_Bootstrap/Page_PaymentEntryPersonal_Bootstrap/input_userDefined3'), "value", "udf3 data", 10)) {				
				isRequiredTextPresent = true
				println(isRequiredTextPresent)
				
			}
			else {
				isRequiredTextPresent = false
			}
		}

//		WebUI.closeBrowser()
		
}