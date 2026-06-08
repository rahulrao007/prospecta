package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class LookupReferenceConfigurationPage extends Locators {
	
	 Common common;
	    IAuthenticationService authenticationService;
	    IEnvironmentService environmentService;
	    CreationOfParentWithChild creationOfParentWithChild;

	    public LookupReferenceConfigurationPage(WebDriver driver) {
	        super(driver);
	        common = new Common(driver);
	        PageFactory.initElements(this.driver, this);
	        authenticationService = new AuthenticationService();
	        environmentService = new EnvironmentService();
	        creationOfParentWithChild = new CreationOfParentWithChild();
	    }
	    
	    public void goToLookupReference() {
	    	common.waitUntilElementToBeClickable(connectivity).click();
	    	common.log("Click on Connectivity");
	    	common.waitUntilElementToBeClickable(lookupReference).click();
	    	common.log("Click on lookupReference");
	    	common.waitUntilElementToBeClickable(newConnectivity).click();
	    	common.log("Click on New Button");
	    	common.waitUntilElementToBeClickable(newLookupReference).click();
	    	common.log("Click on New Lookup Reference");
	    }
	    
	    
	    public String createNewLookupReference() {
	    	common.waitUntilElementToBeClickable(enterNameLookupReference).click();
	    	common.log("Click on Enter Name");
	    	String randomUniqueString=common.generateRandomChars(6);
	    	String newLookupReferenceName = "AutomationCreated_LookupRef_"+randomUniqueString;
	    	common.findElement(enterNameLookupReference).sendKeys(newLookupReferenceName);
	    	common.waitUntilElementToBeClickable(adaptorTypeLookupReference).click();
	    	common.log("Click on Adaptor Type");
	    	common.waitUntilElementToBeClickable(sapLookupReference).click();
	    	common.log("Click on SAP value");
	    	common.waitUntilElementToBeClickable(aliasLookupReference);
	    	common.jsClick(aliasLookupReference);
	    	common.log("Click on Alias");
	    	common.waitUntilElementToBeClickable(mdoToSap).click();
	    	common.log("Click on MDO TO SAP");
	    	common.waitUntilElementToBeClickable(externalSystemLookupTable).click();
	    	common.findElement(externalSystemLookupTable).sendKeys("ABC");
	    	common.log("Click on External System Lookup Table and entered ABC");
	    	common.waitUntilElementToBeClickable(referenceFieldFromLookupTable).click();
	    	common.type(referenceFieldFromLookupTable,randomUniqueString);
	    	common.log("Click on Reference Field From Lookup Table and "+randomUniqueString);
	    	common.waitUntilElementToBeClickable(textTableLookupReference);
	    	common.jsClick(textTableLookupReference);
	    	common.findElement(textTableLookupReference).sendKeys("DEF");
	    	common.log("Click on Text Table and entered DEF");
	    	common.waitUntilElementToBeClickable(textFieldLookupReference);
	    	common.jsClick(textFieldLookupReference);
	    	common.findElement(textFieldLookupReference).sendKeys("FED");
	    	common.log("Click on Text Field and entered FED");
	    	common.waitUntilElementToBeClickable(selectLanguageField).click();
	    	common.findElement(selectLanguageField).sendKeys("English");
	    	common.log("Click on Select Language Field and entered English");
	    	common.waitUntilElementToBeClickable(referenceFieldFromTextTable).click();
	    	common.findElement(referenceFieldFromTextTable).sendKeys("MDO");
	    	common.log("Click on Reference Field from Text Table and entered MDO");
	    	common.waitUntilElementToBeClickable(activeToggle).click();
	    	common.log("Click on Active toggle");
	    	common.waitUntilElementToBeClickable(saveButton).click();
	    	common.log("Click on Save Button");
	    	return newLookupReferenceName;
	    }
	    
	    public void searchLookupReferenceName(String newLookupReferenceName,SoftAssert softAssert) {
	    	common.waitUntilElementToBeClickable(searchLookup).click();
	    	common.findElement(searchLookup).sendKeys(newLookupReferenceName);
	    	common.log("Click on Search and entered AutomatedLookupReference");
	    	WebElement newLookupReference=common.waitForElementToBeClickable("//tbody[@role='rowgroup']/tr//*[contains(text(),'"+newLookupReferenceName+"')]", 20);
	    	boolean isNewLookupReferenceVisible = common.findElementBy(newLookupReference, "Check if "+newLookupReferenceName+" is visible").isDisplayed();
			softAssert.assertTrue(isNewLookupReferenceVisible, "AutomatedLookupReference should be visible");
	    }
	    
	    public void deleteLookupReference() {
	    	common.waitUntilElementToBeClickable(ellipsisLookupReference);
			common.jsClick(ellipsisLookupReference);
	    	common.log("Click on Ellipsis icon");
	    	common.waitUntilElementToBeClickable(deleteLookupReference).click();
	    	common.log("Click on Delete icon");
	    	common.waitUntilElementToBeClickable(confirmDeleteLookupReference).click();
	    	common.log("Click on Confirm icon");
	    	common.waitUntilElementToBeClickable(searchCrossIcon).click();
	    	common.log("Click on Cross icon");
	    }
	    
	    public void sortFilterAdaptorType() {
	    	common.waitUntilElementToBeClickable(adaptorTypeFilter).click();
	    	common.log("Click on Adaptor Type filter");
	    	common.waitUntilElementToBeClickable(sapAdaptorTypeValue);
	    	common.jsClick(sapAdaptorTypeValue);
	    	common.log("Click on SAP Adaptor Type value");
	    	common.waitUntilElementToBeClickable(applyButtonLookupReference).click();
	    	common.log("Click on Apply button");
	    }
	    
	    public void sortFilterLookupTable() {
	    	common.waitUntilElementToBeClickable(lookupTableFilter).click();
	    	common.log("Click on Lookup Table filter");
	    	common.waitUntilElementToBeClickable(T438MLookupTableValue);
	    	common.jsClick(T438MLookupTableValue);
	    	common.log("Click on T438M value");
	    	common.waitUntilElementToBeClickable(applyButtonLookupReference).click();
	    	common.log("Click on Apply button");
	    }
	    
	    public void sortFilterLookupField() {
	    	common.waitUntilElementToBeClickable(lookupFieldFilter).click();
	    	common.log("Click on Lookup Field filter");
	    	common.waitUntilElementToBeClickable(MTARTLLookupFieldValue);
	    	common.jsClick(MTARTLLookupFieldValue);
	    	common.log("Click on MTART value");
	    	common.waitUntilElementToBeClickable(applyButtonLookupReference).click();
	    	common.log("Click on Apply button");
	    }
	    
	    public void verifySortedLookupReference(SoftAssert softAssert) {
	    	boolean isMaterialGroupLookupReferenceVisible = common.findElementBy(materialGroupLookupReference, "Check if Material Group Lookup Reference is visible").isDisplayed();
			softAssert.assertTrue(isMaterialGroupLookupReferenceVisible, "Material Group Lookup Reference should be visible");
	    }    
}