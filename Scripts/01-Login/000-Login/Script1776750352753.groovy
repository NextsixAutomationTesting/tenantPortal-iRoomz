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

WebUI.openBrowser('https://sit-tenant.iroomz.com/')

WebUI.maximizeWindow()

WebUI.setText(findTestObject('000-Login/Page_iRoomz Portal (SIT)/input_Email address'), 'stevecarel46@gmail.com')

WebUI.click(findTestObject('000-Login/Page_iRoomz Portal (SIT)/input_password'))

WebUI.setEncryptedText(findTestObject('000-Login/Page_iRoomz Portal (SIT)/input_password'), 'TCkuA+NgGConP3BnS1jHNQ==')

WebUI.click(findTestObject('000-Login/Page_iRoomz Portal (SIT)/span_Sign In'))

WebUI.rightClick(findTestObject('000-Login/Page_iRoomz Portal (SIT)/button_Hi, STEVEN KAY'))

WebUI.verifyElementText(findTestObject('000-Login/Page_iRoomz Portal (SIT)/button_Hi, STEVEN KAY'), 'Hi, STEVEN KAY')

WebUI.click(findTestObject('000-Login/Page_iRoomz Portal (SIT)/span_Logout'))

WebUI.click(findTestObject('000-Login/Page_iRoomz Portal (SIT)/button_forgot password'))

WebUI.setText(findTestObject('000-Login/Page_iRoomz Portal (SIT)/input_Email address'), 'stevecarel46@gmail.com')

WebUI.click(findTestObject('000-Login/Page_iRoomz Portal (SIT)/span_Sign In'))

WebUI.rightClick(findTestObject('000-Login/Page_iRoomz Portal (SIT)/div_Password reset request was sent successfully'))

WebUI.verifyElementText(findTestObject('000-Login/Page_iRoomz Portal (SIT)/div_Password reset request was sent successfully'), 
    'Password reset request was sent successfully. Please check your email to reset your password.')

WebUI.click(findTestObject('000-Login/Page_iRoomz Portal (SIT)/button_forgot password'))

