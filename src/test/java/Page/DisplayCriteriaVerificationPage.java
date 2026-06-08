package Page;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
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

public class DisplayCriteriaVerificationPage extends Locators {
	
	 Common common;
	    IAuthenticationService authenticationService;
	    IEnvironmentService environmentService;
	    CreationOfParentWithChild creationOfParentWithChild;

	    public DisplayCriteriaVerificationPage(WebDriver driver) {
	        super(driver);
	        common = new Common(driver);
	        PageFactory.initElements(this.driver, this);
	        authenticationService = new AuthenticationService();
	        environmentService = new EnvironmentService();
	        creationOfParentWithChild = new CreationOfParentWithChild();
	    }
	    public static String getUniqueTextFieldName() {
	        LocalDateTime now = LocalDateTime.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HHmmssddMMyyyy");
	        String formattedTimestamp = now.format(formatter);
	        return formattedTimestamp;
		}
	    
	    
	    public void newRecordInForm() {
	    	common.waitUntilElementToBeClickable(newRecordBtn).click();
			common.log("Click on the New Record");
			common.waitUntilElementToBeClickable(displayCriteriaForm).click();
			common.log("Clicked on the Display Criteria Form");
	    }
	    
	    public void verifyCodeAndTextIsVisibleInDatasetReferenceField(SoftAssert softAssert) {
			common.waitUntilElementToBeVisible(automateDatasetReferenceField);
	    	common.waitUntilElementToBeClickable(automateDatasetReferenceField).click();
			common.waitForElementToBeClickable(automateDatasetReferenceField,20).sendKeys("FUSE4");
	    	common.log("Click on the Automate Dataset Reference Field and enter FUSE4");
	    	boolean isCodeAndTextVisible = common.findElementBy(codeAndTextDisplayCriteriaValue, "Check if Code(FUSE4) and Text(AV123) is visible").isDisplayed();
			softAssert.assertTrue(isCodeAndTextVisible, "Code and Text should be visible");
			common.waitUntilElementToBeClickable(crossIconNewRecord).click();
			common.log("Clicked on the Cross icon of Transaction screen");
	    }
	    
	    public void changeDisplayCriteriaToCode() {
	    	common.waitUntilElementToBeClickable(codeDisplayCriteria).click();
			common.log("Clicked on the CODE");
			common.waitUntilElementToBeClickable(discardButton).click();
			common.log("Clicked on the Discard");
	    }
	    
	    public void verifyCodeIsVisibleInDatasetReferenceField(SoftAssert softAssert) {
	    	common.waitUntilElementToBeClickable(automateDatasetReferenceField).click();
	    	common.waitForElementToBeClickable(automateDatasetReferenceField,20).sendKeys("FUSE4");
	    	common.log("Click on the Automate Dataset Reference Field and enter FUSE4");
	    	boolean isCodeVisible = common.findElementBy(codeDisplayCriteriaValue, "Check if Code(FUSE4) is visible").isDisplayed();
	    	softAssert.assertTrue(isCodeVisible, "Code should be visible");
			common.waitUntilElementToBeClickable(crossIconNewRecord).click();
			common.log("Clicked on the Cross icon of Transaction screen");
	    }
	    
	    public void changeDisplayCriteriaToText() {
	    	common.waitUntilElementToBeClickable(textDisplayCriteria).click();
			common.log("Clicked on the TEXT");
			common.waitUntilElementToBeClickable(discardButton).click();
			common.log("Clicked on the Discard");
	    }
	    
	    public String verifyTextIsVisibleInDatasetReferenceField(SoftAssert softAssert) {
	    	common.waitUntilElementToBeClickable(displayTextField).click();
	    	String AutomateTimestamp = "AutomateTextField" +DisplayCriteriaVerificationPage.getUniqueTextFieldName();
	    	common.waitForElementToBeClickable(displayTextField,20).sendKeys(AutomateTimestamp);
	    	common.waitUntilElementToBeClickable(automateDatasetReferenceField).click();
	    	common.waitForElementToBeClickable(automateDatasetReferenceField,20).sendKeys("AV123");
	    	common.log("Click on the Automate Dataset Reference Field and enter FUSE4");
	    	boolean isTextVisible = common.findElementBy(textDisplayCriteriaValue, "Check if Text(AV123) is visible").isDisplayed();
	    	softAssert.assertTrue(isTextVisible, "Text should be visible");
	    	common.waitUntilElementToBeClickable(textDisplayCriteriaValue).click();
	    	common.log("Click on AV123 dropdown value");
			common.waitUntilElementToBeClickable(submitBtn).click();
			common.log("Clicked on the Submit button");
			return AutomateTimestamp;
	    }
	    
	    public void searchNewlyCreatedRecord(String newRecordCreated) {
	    	common.waitUntilElementToBeClickable(dSearchBox).click();
	    	String AutomateTimestamp = ""+newRecordCreated;
	    	common.findElement(dSearchBox).sendKeys(AutomateTimestamp);
	    	common.log("Click on Search box and entered "+AutomateTimestamp);
	    	common.waitUntilElementToBeClickable(apply).click();
			common.log("Clicked on the Apply button");
	    }
	    
	    public void verifyTextCodeInListPage(SoftAssert softAssert) {
	    	try {
	    		common.waitUntilElementToBeVisible(AV123ValueInListPage);
	    	}
	    	catch(StaleElementReferenceException e){
	    		common.log("StaleElementReferenceException caught in element");
				common.waitForElementToBeClickable(AV123ValueInListPage,30).click();
	    	}
	    	boolean isTextVisibleInListPage = common.findElementBy(AV123ValueInListPage, "Check if AV123 is visible").isDisplayed();
	    	softAssert.assertTrue(isTextVisibleInListPage, "AV123 Value should be visible");
	    }
	    
	    public void changeDisplayCriteriaBackToCodeAndText() {
	    	common.waitUntilElementToBeClickable(codeAndTextDisplayCriteria).click();
			common.log("Clicked on the CODE and TEXT");
			common.waitUntilElementToBeClickable(discardButton).click();
			common.log("Clicked on the Discard");
	    }
}