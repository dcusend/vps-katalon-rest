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

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent

import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webservice.verification.WSResponseManager
import com.kms.katalon.core.testdata.reader.ExcelFactory as ExcelFactory


def lang, month, year, prompt, results_page, audio_path, day_of_month

	nameSheet = "billDue"
	dataFile = ExcelFactory.getExcelDataWithDefaultSheet("Data Files/billDueDate.xlsx", nameSheet, true)
	numOfRows = dataFile.getRowNumbers()

String url = 'https://qa.velocitypayment.com/vtps/rest/billDueDateValidation'

for (def row = 1; row <= numOfRows; row++)
	{
		
		lang = dataFile.getValue('lang', row)
		month = dataFile.getValue('month', row)
		year = dataFile.getValue('year', row)
		prompt = dataFile.getValue('prompt', row)
		results_page = dataFile.getValue('results_page', row)
		audio_path = dataFile.getValue('audio_path', row)
		day_of_month = dataFile.getValue('day_of_month', row)
		

		
		def body = """
		{
		"language": "${lang}",
		"month": "${month}",
		"year": "${year}",
		"prompt": "${prompt}",
		"results_page": "${results_page}",
		"audio_path": "${audio_path}",
		"day_of_month": "${day_of_month}"}
		"""

		RequestObject request = new RequestObject()
		request.setRestRequestMethod('POST')
		request.setRestUrl(url)


		// Create an ArrayList to store HTTP header properties
		ArrayList<TestObjectProperty> httpHeaderProperties = new ArrayList<TestObjectProperty>()
		
		// Add header properties
		httpHeaderProperties.add(new TestObjectProperty('Authorization',ConditionType.EQUALS, 'BASIC aWFobWVkOmhlbGxvMjIyMg=='))
		httpHeaderProperties.add(new TestObjectProperty('Content-Type', ConditionType.EQUALS, 'application/json'))
		
		// Set the HTTP header properties to the RequestObject
		request.setHttpHeaderProperties(httpHeaderProperties)
		
		//setBodyContent(new BodyContent(body, 'application/json'))
		request.setBodyContent(new HttpTextBodyContent(body, 'application/json'))
		
		
		ResponseObject response = new ResponseObject()
		response = WS.sendRequest(request)
		
		WS.verifyResponseStatusCode(response, 200)
		
		println(response.responseText)

}

